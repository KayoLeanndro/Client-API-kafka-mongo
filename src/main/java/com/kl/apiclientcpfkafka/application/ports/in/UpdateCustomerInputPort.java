package com.kl.apiclientcpfkafka.application.ports.in;

import com.kl.apiclientcpfkafka.application.core.domain.Customer;

public interface UpdateCustomerInputPort {

    void update(Customer customer, String zipCode);
}
