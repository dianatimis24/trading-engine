package trading.client;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public class TradingBot implements Runnable {

    private record SentOrder(int instrument, long sentNanos) {
    }

    private final int botId;
    private final ResponseStats stats;
    private final Random random = new Random();
    private final Map<String, SentOrder> awaitingReply = new ConcurrentHashMap<>();
    private final double[] lastPrice;
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private volatile boolean running = true;
    private int nextRequestId = 1;

    public TradingBot(int botId, ResponseStats stats) {
        this.botId = botId;
        this.stats = stats;
        this.lastPrice = new double[0];
    }

    @Override
    public void run() {
    }

    private void sendOrders() {
    }

    private void readResponses() {
    }

    private void handle(String line) {
    }

    private String nextOrder() {
        return "";
    }

    private void close() {
    }
}
