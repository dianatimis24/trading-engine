package trading.common;

/**
 * Text protocol, one message per line.
 *
 * <pre>{@code
 * Client -> server:
 *   ORDER <requestId> <instrument> <BUY|SELL> <volume> <limitPrice>
 *
 * Server -> client:
 *   PENDING  <requestId> <orderId> <currentPrice>
 *   REJECTED <requestId> <reason>
 *   TRADED   <orderId> <finalPrice>
 *   CANCELED <orderId> <reason>
 *   SHUTDOWN
 * }</pre>
 */
public final class Protocol {

    public static final int PORT = 5000;
    public static final int INSTRUMENT_COUNT = 3;

    public static final String ORDER = "ORDER";
    public static final String PENDING = "PENDING";
    public static final String REJECTED = "REJECTED";
    public static final String TRADED = "TRADED";
    public static final String CANCELED = "CANCELED";
    public static final String SHUTDOWN = "SHUTDOWN";

    public static final String REASON_ORDER_FAILED = "ORDER_FAILED";
    public static final String REASON_INVALID_REQUEST = "INVALID_REQUEST";
    public static final String REASON_EXPIRED = "EXPIRED";
    public static final String REASON_SHUTDOWN = "SERVER_SHUTDOWN";

    private Protocol() {
    }
}
