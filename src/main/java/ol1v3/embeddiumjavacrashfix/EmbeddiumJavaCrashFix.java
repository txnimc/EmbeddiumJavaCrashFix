package ol1v3.embeddiumjavacrashfix;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class EmbeddiumJavaCrashFix {
    public static final String MOD_ID = "embeddiumjavacrashfix";
    public static final Logger LOG = LoggerFactory.getLogger("Embeddium Java Crash Fix");

    private EmbeddiumJavaCrashFix() {
    }

    public static void init() {
        Runtime.Version java = Runtime.version();
        if (!CompilerRules.affected(java)) {
            LOG.info("Java {} doesn't have the compiler bug, nothing to do", java);
            return;
        }
        try {
            LOG.info("Java {} has the compiler bug: {}", java, CompilerRules.apply());
        } catch (Exception | LinkageError e) {
            LOG.warn("Couldn't set the compiler rules, so Java may still crash in Embeddium's chunk code", e);
        }
    }
}
