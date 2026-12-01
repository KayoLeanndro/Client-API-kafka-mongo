package com.kl.apiclientcpfkafka.adapters.in.controller.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerRequest {
    @NotBlank
    String name;

    @NotBlank
    String cpf;

    @NotBlank
    String zipCode;
}
