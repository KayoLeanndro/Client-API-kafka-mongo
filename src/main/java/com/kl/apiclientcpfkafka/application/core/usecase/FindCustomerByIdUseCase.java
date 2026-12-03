package com.kl.apiclientcpfkafka.application.core.usecase;

import com.kl.apiclientcpfkafka.adapters.in.controller.response.CustomerResponse;
import com.kl.apiclientcpfkafka.application.core.domain.Customer;
import com.kl.apiclientcpfkafka.application.exceptions.ObjectNotFoundException;
import com.kl.apiclientcpfkafka.application.ports.in.FindCustomerByIdInputPort;
import com.kl.apiclientcpfkafka.application.ports.out.FindCustomerByIdOutputPort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FindCustomerByIdUseCase implements FindCustomerByIdInputPort {

    private FindCustomerByIdOutputPort findCustomerByIdOutputPort;

    public FindCustomerByIdUseCase(FindCustomerByIdOutputPort findCustomerByIdOutputPort){
        this.findCustomerByIdOutputPort = findCustomerByIdOutputPort;
    }

    @Override
    public Optional<Customer> findCustomerById(String customerId) {
        return Optional.of(findCustomerByIdOutputPort.findCustomerById(customerId).orElseThrow(() -> new ObjectNotFoundException(customerId)));
    }
}
