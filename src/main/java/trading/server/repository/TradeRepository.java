package trading.server.repository;

import java.io.PrintWriter;

import trading.common.Order;

public class TradeRepository {
    private PrintWriter orders;
    private PrintWriter executions;
    private PrintWriter cancellations;
    private PrintWriter audit;
    private long nextExecutionId = 1;
    private long nextCancellationId = 1;

    public TradeRepository(String directory) {
    }

    public synchronized void logOrder(Order order) {
    }

    public synchronized void logExecution(Order order, double finalPrice, double commission) {
    }

    public synchronized void logCancellation(Order order, String reason) {
    }

    public synchronized void writeAudit(String report) {
    }

    public synchronized void close() {
    }
}
