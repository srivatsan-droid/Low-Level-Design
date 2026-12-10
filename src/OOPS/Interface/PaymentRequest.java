package OOPS.Interface;

public class PaymentRequest {
    private final String orderId;
    private final double amount;
    private final String currency;
    private final String provider;

    public PaymentRequest(String orderId, double amount, String currency, String provider) {
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
        this.provider = provider;
    }

    public String getOrderId() { return orderId; }
    public double getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getProvider() { return provider; }
}
