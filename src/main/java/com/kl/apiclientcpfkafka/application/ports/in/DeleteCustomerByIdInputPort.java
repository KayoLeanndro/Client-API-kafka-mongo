package com.kl.apiclientcpfkafka.application.ports.in;

import com.kl.apiclientcpfkafka.application.core.domain.Customer;

import java.util.Optional;

public interface DeleteCustomerByIdInputPort {
    void delete(String customerId);
}
