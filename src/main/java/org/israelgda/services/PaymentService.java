package org.israelgda.services;

import org.israelgda.commons.Payment;
import org.israelgda.commons.PaymentMethod;

public interface PaymentService {

    PaymentMethod supports();
    String doPayment(Payment payment);
}
