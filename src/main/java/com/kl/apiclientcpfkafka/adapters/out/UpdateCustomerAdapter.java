package com.kl.apiclientcpfkafka.adapters.out;

import com.kl.apiclientcpfkafka.adapters.out.repository.CustomerRepository;
import com.kl.apiclientcpfkafka.adapters.out.repository.entity.CustomerEntity;
import com.kl.apiclientcpfkafka.adapters.out.repository.mapper.CustomerEntityMapper;
import com.kl.apiclientcpfkafka.adapters.out.repository.mapper.CustomerEntityMapperImpl;
import com.kl.apiclientcpfkafka.application.core.domain.Customer;
import com.kl.apiclientcpfkafka.application.ports.out.UpdateCustomerOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UpdateCustomerAdapter implements UpdateCustomerOutputPort {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerEntityMapper customerEntityMapper;

    @Override
    public void update(Customer customer){
        var customerEntity = customerEntityMapper.toCustomerEntity(customer);
        customerRepository.save(customerEntity);
    }



}
