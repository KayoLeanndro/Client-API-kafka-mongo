package com.kl.apiclientcpfkafka.adapters.in.controller.response;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerResponse {
    String name;
    String cpf;
    String zipCode;
}
