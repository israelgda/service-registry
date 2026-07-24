package org.israelgda.services;


import jakarta.enterprise.context.ApplicationScoped;
import org.israelgda.commons.Payment;
import org.israelgda.commons.PaymentMethod;

@ApplicationScoped
public class CreditCardPaymentService implements PaymentService {

    @Override
    public PaymentMethod supports() {
        return PaymentMethod.CREDIT_CARD;
    }

    @Override
    public String doPayment(Payment payment) {
        return "Processing payment order: " + payment.orderId() +
                " with payment method: " + supports();
    }
}
