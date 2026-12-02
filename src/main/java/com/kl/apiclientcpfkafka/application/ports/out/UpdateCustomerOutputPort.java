package com.kl.apiclientcpfkafka.application.ports.out;

import com.kl.apiclientcpfkafka.application.core.domain.Customer;

public interface UpdateCustomerOutputPort {

    void update(Customer customer);
}
