package com.kl.apiclientcpfkafka.config;

import com.kl.apiclientcpfkafka.adapters.out.FindAddressByZipCodeAdapter;
import com.kl.apiclientcpfkafka.adapters.out.FindCustomerByIdAdapter;
import com.kl.apiclientcpfkafka.adapters.out.UpdateCustomerAdapter;
import com.kl.apiclientcpfkafka.application.core.usecase.FindCustomerByIdUseCase;
import com.kl.apiclientcpfkafka.application.core.usecase.UpdateCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UpdateCustomerConfig {
    @Bean
    public UpdateCustomerUseCase updateCustomerUseCase(
            FindCustomerByIdUseCase findCustomerByIdUseCase,
            FindAddressByZipCodeAdapter findAddressByZipCodeAdapter,
            UpdateCustomerAdapter updateCustomerAdapter
    ){
        return new UpdateCustomerUseCase(findCustomerByIdUseCase, findAddressByZipCodeAdapter, updateCustomerAdapter);
    }

}
