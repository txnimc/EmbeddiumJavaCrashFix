package ol1v3.embeddiumjavacrashfix;


/** Client-only setup, called by each loader's client entry after {@link EmbeddiumJavaCrashFix#init}. Never runs on a dedicated server. */
public final class EmbeddiumJavaCrashFixClient {
    private EmbeddiumJavaCrashFixClient() {
    }

    public static void init() {
        EmbeddiumJavaCrashFix.LOG.info("{} client ready", EmbeddiumJavaCrashFix.NAME);
    }
}
