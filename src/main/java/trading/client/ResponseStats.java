package trading.client;

public class ResponseStats {

    private long ordersSent;
    private long responses;
    private long totalResponseNanos;
    private long pending;
    private long rejected;
    private long traded;
    private long canceled;
    private long startNanos;
    private long endNanos;

    public synchronized void start() {
    }

    public synchronized void stop() {
    }

    public synchronized void recordSent() {
    }

    public synchronized void recordResponse(String status, long responseNanos) {
    }

    public synchronized void recordFinalStatus(String status) {
    }

    public synchronized double averageResponseMillis() {
        return 0;
    }

    public synchronized double throughputPerSecond() {
        return 0;
    }

    public synchronized String summary() {
        return "";
    }

    public synchronized void writeTo(String file) {
    }
}
