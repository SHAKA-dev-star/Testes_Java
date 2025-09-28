package questao_1.interfaces;

import questao_1.classes.PaymentResult;

public interface PaymentService {
    boolean processPayment(double amount, String cardNumber);
    PaymentResult getPaymentStatus(String transactionId);
    void refundPayment(String transactionId, double amount);
}

