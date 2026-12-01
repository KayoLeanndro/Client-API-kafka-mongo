package com.kl.apiclientcpfkafka.application.ports.in;

import com.kl.apiclientcpfkafka.adapters.in.controller.response.CustomerResponse;
import com.kl.apiclientcpfkafka.application.core.domain.Customer;

import java.util.Optional;

public interface FindCustomerByIdInputPort {
    Optional<Customer> findCustomerById(String customerId);
}
