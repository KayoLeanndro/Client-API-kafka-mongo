package com.kl.apiclientcpfkafka.application.core.usecase;

import com.kl.apiclientcpfkafka.adapters.in.consumer.message.CustomerMessage;
import com.kl.apiclientcpfkafka.application.core.domain.Customer;
import com.kl.apiclientcpfkafka.application.ports.in.InsertCustomerInputPort;
import com.kl.apiclientcpfkafka.application.ports.out.FindAddressByZipCodeOutputPort;
import com.kl.apiclientcpfkafka.application.ports.out.InsertCustomerOutputPort;
import com.kl.apiclientcpfkafka.application.ports.out.SendCpfForValidationOutputPort;
import org.springframework.stereotype.Service;

@Service
public class InsertCustomerUseCase implements InsertCustomerInputPort {

    private final FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort;

    private final InsertCustomerOutputPort insertCustomerOutputPort;

    private final SendCpfForValidationOutputPort sendCpfForValidationOutputPort;

    public InsertCustomerUseCase(FindAddressByZipCodeOutputPort findAddressByZipCodeOutputPort,
                                 InsertCustomerOutputPort insertCustomerOutputPort,
                                 SendCpfForValidationOutputPort sendCpfForValidationOutputPort) {
        this.findAddressByZipCodeOutputPort = findAddressByZipCodeOutputPort;
        this.insertCustomerOutputPort = insertCustomerOutputPort;
        this.sendCpfForValidationOutputPort = sendCpfForValidationOutputPort;
    }

    @Override
    public void insert(Customer customer, String zipCode){
        var address = findAddressByZipCodeOutputPort.find(zipCode);
        customer.setAddress(address);

        insertCustomerOutputPort.insert(customer);
        sendCpfForValidationOutputPort.send(customer.getCpf());
    }

}
