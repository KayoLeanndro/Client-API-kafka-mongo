package com.kl.apiclientcpfkafka.application.ports.in;

import com.kl.apiclientcpfkafka.application.core.domain.Customer;

public interface  InsertCustomerInputPort{
    void insert(Customer customer, String zipCode);
}

