package com.kl.apiclientcpfkafka.adapters.out;

import com.kl.apiclientcpfkafka.adapters.out.client.FindAddressByZipCodeClient;
import com.kl.apiclientcpfkafka.adapters.out.client.mapper.AddressResponseMapper;
import com.kl.apiclientcpfkafka.application.core.domain.Address;
import com.kl.apiclientcpfkafka.application.ports.out.FindAddressByZipCodeOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FindAddressByZipCodeAdapter implements FindAddressByZipCodeOutputPort {

    @Autowired
    private FindAddressByZipCodeClient findAddressByZipCodeClient;
    @Autowired
    private AddressResponseMapper addressResponseMapper;

    @Override
    public Address find(String zipCode) {
        var addressResponse = findAddressByZipCodeClient.find(zipCode);
        return addressResponseMapper.toAddRAddress(addressResponse);
    }
}

