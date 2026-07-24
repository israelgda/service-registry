package org.israelgda.services;


import jakarta.enterprise.context.ApplicationScoped;
import org.israelgda.commons.PaymentType;

@ApplicationScoped
public class CreditCardPaymentService implements PaymentService {

    @Override
    public String paymentType() {
        return PaymentType.CREDIT_CARD.name();
    }

    @Override
    public String doPyament() {
        return "Processing credit card payment...";
    }
}
