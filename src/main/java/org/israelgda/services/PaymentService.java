package org.israelgda.services;

import org.israelgda.commons.PaymentMethod;

public interface PaymentService {

    PaymentMethod supports();
    String doPyament();
}
