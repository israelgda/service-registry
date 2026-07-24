package org.israelgda.commons;

public record Payment(
        String orderId,
        PaymentMethod paymentMethod
) {

}
