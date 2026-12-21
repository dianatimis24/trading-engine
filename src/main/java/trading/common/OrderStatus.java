package trading.common;

public enum OrderStatus {
    PENDING,
    TRADED,
    CANCELED,
    REJECTED;

    public boolean isFinal() {
        return this != PENDING;
    }
}