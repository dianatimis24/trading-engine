package trading.client;

public final class ClientConfig {

    public static final String HOST = "localhost";
    public static final int DEFAULT_BOTS = 5;
    public static final long ORDER_INTERVAL_MILLIS = 1000;
    public static final int MAX_VOLUME_PER_ORDER = 20;
    public static final double INITIAL_PRICE = 100.0;
    public static final double LIMIT_PRICE_SPREAD = 0.02;
    public static final String RESULTS_FILE = "data/client-stats.txt";

    private ClientConfig() {
    }
}
