package com.kl.apiclientcpfkafka.application.ports.out;

import com.kl.apiclientcpfkafka.application.core.domain.Address;

public interface FindAddressByZipCodeOutputPort {

    Address find(String zipCode);

}
