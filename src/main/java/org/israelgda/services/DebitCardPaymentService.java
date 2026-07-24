package org.israelgda.services;


import jakarta.enterprise.context.ApplicationScoped;
import org.israelgda.commons.PaymentType;

@ApplicationScoped
public class DebitCardPaymentService implements PaymentService {

    @Override
    public PaymentType supports() {
        return PaymentType.DEBIT_CARD;
    }

    @Override
    public String doPyament() {
        return "Processing debit card payment...";
    }
}
