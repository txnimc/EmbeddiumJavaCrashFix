package ol1v3.embeddiumjavacrashfix;

import ol1v3.embeddiumjavacrashfix.platform.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common entry point. Every loader's entry class (platform/<loader>) calls {@link #init} first, on the client and on
 * a dedicated server. Keep loader-specific code out of here: ask {@link Platform#get()} for what differs.
 */
public final class EmbeddiumJavaCrashFix {
    public static final String MOD_ID = "embeddiumjavacrashfix";
    public static final String NAME = "Embeddium Java Crash Fix";
    public static final Logger LOG = LoggerFactory.getLogger(NAME);

    private EmbeddiumJavaCrashFix() {
    }

    public static void init(Platform platform) {
        Platform.set(platform);
        LOG.info("{} loaded on {}", NAME, platform.loader());
    }
}
