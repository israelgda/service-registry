package org.israelgda.services;


import jakarta.enterprise.context.ApplicationScoped;
import org.israelgda.commons.PaymentType;

@ApplicationScoped
public class CreditCardPaymentService implements PaymentService {

    @Override
    public PaymentType supports() {
        return PaymentType.CREDIT_CARD;
    }

    @Override
    public String doPyament() {
        return "Processing credit card payment...";
    }
}
