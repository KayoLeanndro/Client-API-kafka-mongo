package com.kl.apiclientcpfkafka.adapters.in.controller.mapper;

import com.kl.apiclientcpfkafka.adapters.in.controller.request.CustomerRequest;
import com.kl.apiclientcpfkafka.adapters.in.controller.response.CustomerResponse;
import com.kl.apiclientcpfkafka.adapters.out.client.response.AddressResponse;
import com.kl.apiclientcpfkafka.application.core.domain.Address;
import com.kl.apiclientcpfkafka.application.core.domain.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "address", ignore = true)
    @Mapping(target = "isValidCpf", ignore = true)
    Customer toCustomer(CustomerRequest customerRequest);

    @Mapping(source = "address", target = "addressResponse")
    CustomerResponse toCustomerResponse(Customer customer);
}
