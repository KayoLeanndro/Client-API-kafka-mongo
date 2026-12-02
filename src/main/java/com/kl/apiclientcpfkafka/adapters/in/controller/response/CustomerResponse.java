package com.kl.apiclientcpfkafka.adapters.in.controller.response;

import com.kl.apiclientcpfkafka.adapters.out.client.response.AddressResponse;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerResponse {
    private String name;
    private AddressResponse addressResponse;
    private String cpf;
    private Boolean isValidCpf;
}
