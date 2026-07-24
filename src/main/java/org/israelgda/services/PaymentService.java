package org.israelgda.services;

import org.israelgda.commons.PaymentType;

public interface PaymentService {

    PaymentType supports();
    String doPyament();
}
