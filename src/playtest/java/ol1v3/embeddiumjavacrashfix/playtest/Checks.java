package ol1v3.embeddiumjavacrashfix.playtest;

import java.lang.management.ManagementFactory;
import javax.management.ObjectName;
import ol1v3.comparator.api.CheckSet;

public final class Checks implements CheckSet {
    @Override
    public void register() {
        ol1v3.comparator.api.Checks.register("compiler_rules", () -> {
            try {
                Object rules = ManagementFactory.getPlatformMBeanServer().invoke(
                    new ObjectName("com.sun.management:type=DiagnosticCommand"), "compilerDirectivesPrint",
                    new Object[] {new String[0]}, new String[] {String[].class.getName()});
                boolean set = String.valueOf(rules).contains("ClonedChunkSectionCache.acquire");
                return ol1v3.comparator.api.Checks.result(set, "rules " + (set ? "set" : "missing"));
            } catch (Exception e) {
                return ol1v3.comparator.api.Checks.result(false, e.toString());
            }
        });
    }
}
