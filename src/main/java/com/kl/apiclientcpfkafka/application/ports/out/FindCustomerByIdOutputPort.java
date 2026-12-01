package com.kl.apiclientcpfkafka.application.ports.out;

import com.kl.apiclientcpfkafka.application.core.domain.Customer;

import java.util.Optional;

public interface FindCustomerByIdOutputPort {

    Optional<Customer> findCustomerById(String customerId);
}
