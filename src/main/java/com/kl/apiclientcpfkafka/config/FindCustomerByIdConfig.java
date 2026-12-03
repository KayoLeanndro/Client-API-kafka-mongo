package com.kl.apiclientcpfkafka.config;

import com.kl.apiclientcpfkafka.adapters.out.FindAddressByZipCodeAdapter;
import com.kl.apiclientcpfkafka.adapters.out.FindCustomerByIdAdapter;
import com.kl.apiclientcpfkafka.adapters.out.InsertCustomerAdapter;
import com.kl.apiclientcpfkafka.application.core.usecase.FindCustomerByIdUseCase;
import com.kl.apiclientcpfkafka.application.core.usecase.InsertCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FindCustomerByIdConfig {
    @Bean
    public FindCustomerByIdUseCase findCustomerByIdUseCase(
            FindCustomerByIdAdapter findCustomerByIdAdapter
    ){
        return new FindCustomerByIdUseCase(findCustomerByIdAdapter);
    }
}
