package com.kl.apiclientcpfkafka.adapters.out;

import com.kl.apiclientcpfkafka.adapters.out.repository.CustomerRepository;
import com.kl.apiclientcpfkafka.application.ports.out.DeleteCustomerByIdOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DeleteCustomerByIdAdapter implements DeleteCustomerByIdOutputPort {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public void delete(String customerId) {
       customerRepository.deleteById(customerId);
    }
}
