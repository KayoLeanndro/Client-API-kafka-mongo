package com.kl.apiclientcpfkafka.adapters.out.client.mapper;

import ch.qos.logback.core.model.ComponentModel;
import com.kl.apiclientcpfkafka.adapters.out.client.response.AddressResponse;
import com.kl.apiclientcpfkafka.application.core.domain.Address;
import org.mapstruct.Mapper;

import java.awt.*;

@Mapper(componentModel = "spring")
public interface AddressResponseMapper {
    Address toAddRAddress(AddressResponse addressResponse);
}
