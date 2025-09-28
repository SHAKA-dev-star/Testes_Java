package questao_1.classes;

import questao_1.interfaces.PaymentService;
import questao_1.classes.PaymentResult;

import java.util.*;

public class MockPaymentService implements PaymentService {

    public int processPaymentCallCount = 0;
    public int getPaymentStatusCallCount = 0;
    public int refundPaymentCallCount = 0;

    public List<ProcessPaymentCall> processPaymentCalls = new ArrayList<>();
    public List<String> getPaymentStatusCalls = new ArrayList<>();
    public List<RefundPaymentCall> refundPaymentCalls = new ArrayList<>();

    public boolean configuredProcessPaymentReturn = true;
    public Map<String, PaymentResult> configuredPaymentStatuses = new HashMap<>();

    @Override
    public boolean processPayment(double amount, String cardNumber) {
        processPaymentCallCount++;
        processPaymentCalls.add(new ProcessPaymentCall(amount, cardNumber));
        return configuredProcessPaymentReturn;
    }

    @Override
    public questao_1.classes.PaymentResult getPaymentStatus(String transactionId) {
        getPaymentStatusCallCount++;
        getPaymentStatusCalls.add(transactionId);
        return configuredPaymentStatuses.get(transactionId);
    }

    @Override
    public void refundPayment(String transactionId, double amount) {
        refundPaymentCallCount++;
        refundPaymentCalls.add(new RefundPaymentCall(transactionId, amount));
    }

    public boolean wasProcessPaymentCalledWith(double amount, String cardNumber) {
        return processPaymentCalls.stream()
                .anyMatch(call -> call.amount == amount && call.cardNumber.equals(cardNumber));
    }

    public boolean wasRefundPaymentCalledWith(String transactionId, double amount) {
        return refundPaymentCalls.stream()
                .anyMatch(call -> call.transactionId.equals(transactionId) && call.amount == amount);
    }

    public static class ProcessPaymentCall {
        public final double amount;
        public final String cardNumber;

        public ProcessPaymentCall(double amount, String cardNumber) {
            this.amount = amount;
            this.cardNumber = cardNumber;
        }
    }

    public static class RefundPaymentCall {
        public final String transactionId;
        public final double amount;

        public RefundPaymentCall(String transactionId, double amount) {
            this.transactionId = transactionId;
            this.amount = amount;
        }
    }
}
