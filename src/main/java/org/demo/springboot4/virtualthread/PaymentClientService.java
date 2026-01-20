package org.demo.springboot4.virtualthread;

import org.springframework.stereotype.Service;

@Service
public class PaymentClientService implements PaymentClient{
    @Override
    public Payment getPayment(Long id) {
        return null;
    }
}
