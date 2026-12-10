package OOPS.Interface;

public class PaymentResult {
    private final PaymentStatus status;
    private final String transactionId;

    public PaymentResult(PaymentStatus status,String transactionId) {
        this.status = status;
        this.transactionId = transactionId;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public String getTransactionId() {
        return transactionId;
    }
}
