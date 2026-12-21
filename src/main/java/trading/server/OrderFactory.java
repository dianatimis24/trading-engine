package trading.server;

import trading.common.Order;
import trading.common.OrderStatus;
import trading.common.OrderType;

import java.util.concurrent.atomic.AtomicLong;

public class OrderFactory {

    private final AtomicLong nextId = new AtomicLong(1);

    public Order createPending(int clientId, int instrument, OrderType type, int volume, double limitPrice) {
        return new Order(nextId.getAndIncrement(), clientId, instrument, type, volume, limitPrice, System.currentTimeMillis(), OrderStatus.PENDING);
    }
}
