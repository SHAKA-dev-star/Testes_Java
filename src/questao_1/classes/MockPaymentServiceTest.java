package questao_1.classes;

public class MockPaymentServiceTest {
    public static void main(String[] args) {
        questao_1.classes.MockPaymentService mock = new questao_1.classes.MockPaymentService();

        mock.configuredProcessPaymentReturn = true;
        mock.configuredPaymentStatuses.put("tx123", new PaymentResult("tx123", "SUCCESS"));

        boolean result = mock.processPayment(100.0, "4111111111111111");
        questao_1.classes.PaymentResult status = mock.getPaymentStatus("tx123");
        mock.refundPayment("tx123", 100.0);

        System.out.println("processPaymentCallCount: " + mock.processPaymentCallCount);
        System.out.println("getPaymentStatusCallCount: " + mock.getPaymentStatusCallCount);
        System.out.println("refundPaymentCallCount: " + mock.refundPaymentCallCount);

        System.out.println("Retorno processPayment: " + result);
        System.out.println("Retorno getPaymentStatus: " + status);

        System.out.println("processPayment chamado com (100.0, '4111111111111111')? "
                + mock.wasProcessPaymentCalledWith(100.0, "4111111111111111"));

        System.out.println("refundPayment chamado com ('tx123', 100.0)? "
                + mock.wasRefundPaymentCalledWith("tx123", 100.0));
    }
}

