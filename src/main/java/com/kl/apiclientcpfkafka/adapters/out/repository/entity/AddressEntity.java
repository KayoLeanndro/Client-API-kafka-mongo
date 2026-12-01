package com.kl.apiclientcpfkafka.adapters.out.repository.entity;

import com.kl.apiclientcpfkafka.application.core.domain.Address;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "address")
public class AddressEntity extends Address {
    private String street;
    private String city;
    private String state;
}
