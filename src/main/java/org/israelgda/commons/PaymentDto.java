package org.israelgda.commons;

public record PaymentDto(
        String orderId,
        String paymentMethod
) {

    public Payment toPayment() {
        return new Payment(orderId, PaymentMethod.valueOf(paymentMethod));
    }
}
