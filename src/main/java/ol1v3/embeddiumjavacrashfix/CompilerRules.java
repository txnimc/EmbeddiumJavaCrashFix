package ol1v3.embeddiumjavacrashfix;

import java.lang.management.ManagementFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import javax.management.JMException;
import javax.management.ObjectName;

/**
 * Keeps Java's optimizing compiler (C2) away from the Embeddium methods it crashes on.
 *
 * <p>The January 2025 security fix JDK-8330045 made C2's {@code BoolNode::Ideal} read a type without a null check. When
 * C2 inlines a fastutil map's {@code rehash} into a branch that turns out to be dead, that type is missing and the whole
 * game crashes. Java 24.0.2 and later have the check (JDK-8349584); 17 and 21 never got it.
 *
 * <p>The rules are the same as Java's {@code -XX:CompilerDirectivesFile}, set from inside the game, so they need no
 * launch options. The methods still get compiled by C1, and everything they call is still optimized by C2 on its own.
 */
final class CompilerRules {
    private static final String CLONED = "me/jellysquid/mods/sodium/client/world/cloned/ClonedChunkSection";

    /** Copying one chunk section: the methods in the crash logs, plus the two that fill the fastutil maps. */
    static final List<String> METHODS = List.of(
        CLONED + "Cache.acquire",
        CLONED + "Cache.clone",
        CLONED + ".<init>",
        CLONED + ".copyBlockEntities",
        CLONED + ".copyBlockEntityRenderData");

    private CompilerRules() {
    }

    /** Only the long-term versions without the check: 23.0.2, 24 and 24.0.1 have the bug too, but the mod stays off on Java 23+. */
    static boolean affected(Runtime.Version java) {
        return switch (java.feature()) {
            case 17 -> java.update() >= 14;
            case 21 -> java.update() >= 6;
            default -> false;
        };
    }

    /** The first rule that matches a method wins: no C2 for the methods themselves, no inlining them into their callers. */
    static String json() {
        return "[{match: [" + quoted("") + "], c2: {Exclude: true}},"
            + " {match: [\"me/jellysquid/mods/sodium/*.*\"], inline: [" + quoted("-") + "]}]";
    }

    private static String quoted(String prefix) {
        StringBuilder out = new StringBuilder();
        for (String method : METHODS) out.append(out.isEmpty() ? "\"" : ", \"").append(prefix).append(method).append('"');
        return out.toString();
    }

    /** Returns Java's answer. It reports a bad rule as text, not as an exception. */
    static String apply() throws java.io.IOException, JMException {
        Path file = Files.createTempFile("embeddium-java-crash-fix", ".json");
        try {
            Files.writeString(file, json());
            Object answer = ManagementFactory.getPlatformMBeanServer().invoke(
                new ObjectName("com.sun.management:type=DiagnosticCommand"), "compilerDirectivesAdd",
                new Object[] {new String[] {file.toString()}}, new String[] {String[].class.getName()});
            String text = String.valueOf(answer).strip();
            if (!text.contains("directives added")) throw new JMException(text);
            return text;
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
