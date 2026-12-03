package com.kl.apiclientcpfkafka.adapters.in.consumer.mapper;

import com.kl.apiclientcpfkafka.adapters.in.consumer.message.CustomerMessage;
import com.kl.apiclientcpfkafka.application.core.domain.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMessagerMapper {

    @Mapping(target = "address", ignore = true)
    Customer toCustomer(CustomerMessage customerMessage);
}
