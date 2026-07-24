package org.israelgda.services;


import jakarta.enterprise.context.ApplicationScoped;
import org.israelgda.commons.PaymentMethod;

@ApplicationScoped
public class DebitCardPaymentService implements PaymentService {

    @Override
    public PaymentMethod supports() {
        return PaymentMethod.DEBIT_CARD;
    }

    @Override
    public String doPyament() {
        return "Processing debit card payment...";
    }
}
