package com.kl.apiclientcpfkafka.adapters.out.repository.entity;

import com.kl.apiclientcpfkafka.application.core.domain.Address;
import com.kl.apiclientcpfkafka.application.core.domain.Customer;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document("customer")
public class CustomerEntity extends Customer {
    private String id;
    private String name;
    private AddressEntity address;
    private String cpf;
    private Boolean isValidCpf;
}
