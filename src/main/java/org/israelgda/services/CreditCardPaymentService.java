package org.israelgda.services;


import jakarta.enterprise.context.ApplicationScoped;
import org.israelgda.commons.PaymentMethod;

@ApplicationScoped
public class CreditCardPaymentService implements PaymentService {

    @Override
    public PaymentMethod supports() {
        return PaymentMethod.CREDIT_CARD;
    }

    @Override
    public String doPyament() {
        return "Processing credit card payment...";
    }
}
