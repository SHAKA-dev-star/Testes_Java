package questao_1.classes;

public class PaymentResult {
    private final String transactionId;
    private final String status;

    public PaymentResult(String transactionId, String status) {
        this.transactionId = transactionId;
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "PaymentResult{transactionId='" + transactionId + "', status='" + status + "'}";
    }
}
