package com.kl.apiclientcpfkafka.adapters.out;

import com.kl.apiclientcpfkafka.adapters.out.repository.CustomerRepository;
import com.kl.apiclientcpfkafka.adapters.out.repository.mapper.CustomerEntityMapper;
import com.kl.apiclientcpfkafka.application.core.domain.Customer;
import com.kl.apiclientcpfkafka.application.ports.out.FindCustomerByIdOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class FindCustomerByIdAdapter implements FindCustomerByIdOutputPort {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerEntityMapper customerEntityMapper;

    @Override
    public Optional<Customer> findCustomerById(String customerId) {
        return Optional.of(customerRepository.findById(customerId)
                .map(customerEntityMapper::toCustomer).orElseThrow(() -> new RuntimeException("Customer not found")));
    }
}
