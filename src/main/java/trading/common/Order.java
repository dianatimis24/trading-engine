package trading.common;

import java.util.Locale;
import java.util.Objects;

public record Order(
        long orderId,
        int clientId,
        int instrument,
        OrderType type,
        int volume,
        double limitPrice,
        long placementTime,
        OrderStatus status) {

    public Order {
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(status, "status must not be null");

        if (volume <= 0) {
            throw new IllegalArgumentException("volume must be positive");
        }

        if (limitPrice <= 0) {
            throw new IllegalArgumentException("limitPrice must be positive");
        }
    }

    public Order withStatus(OrderStatus newStatus) {
        return new Order(orderId, clientId, instrument, type, volume, limitPrice, placementTime, newStatus);
    }

    public boolean canExecuteAt(double marketPrice) {
        return type == OrderType.BUY ? marketPrice <= limitPrice : marketPrice >= limitPrice;
    }

    public boolean isExpired(long currentTime, long expirationMillis) {
        return currentTime - placementTime > expirationMillis;
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%d,%d,%d,%s,%d,%.2f,%s,%d",
                orderId, clientId, instrument, type, volume, limitPrice, status, placementTime);
    }
}