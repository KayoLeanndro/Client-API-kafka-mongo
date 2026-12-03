package com.kl.apiclientcpfkafka.adapters.in.consumer;

import com.kl.apiclientcpfkafka.adapters.in.consumer.mapper.CustomerMessagerMapper;
import com.kl.apiclientcpfkafka.adapters.in.consumer.message.CustomerMessage;
import com.kl.apiclientcpfkafka.application.ports.in.UpdateCustomerInputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ReceiveValidetedCpfConsumer {

    @Autowired
    private UpdateCustomerInputPort updateCustomerInputPort;

    @Autowired
    private CustomerMessagerMapper customerMessagerMapper;

    @KafkaListener(topics = "tp-cpf-validated", groupId = "santana")
    public void recive(CustomerMessage customerMessage){
        var customer = customerMessagerMapper.toCustomer(customerMessage);
        updateCustomerInputPort.update(customer, customerMessage.getZipCode());
    }
}
