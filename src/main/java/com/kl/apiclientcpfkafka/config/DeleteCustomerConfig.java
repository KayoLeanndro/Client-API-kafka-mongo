package com.kl.apiclientcpfkafka.config;

import com.kl.apiclientcpfkafka.adapters.out.DeleteCustomerByIdAdapter;
import com.kl.apiclientcpfkafka.adapters.out.FindAddressByZipCodeAdapter;
import com.kl.apiclientcpfkafka.adapters.out.InsertCustomerAdapter;
import com.kl.apiclientcpfkafka.application.core.usecase.DeleteCustomerByIdUseCase;
import com.kl.apiclientcpfkafka.application.core.usecase.FindCustomerByIdUseCase;
import com.kl.apiclientcpfkafka.application.core.usecase.InsertCustomerUseCase;
import com.kl.apiclientcpfkafka.application.ports.in.FindCustomerByIdInputPort;
import com.kl.apiclientcpfkafka.application.ports.out.DeleteCustomerByIdOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DeleteCustomerConfig {


    @Bean
    public DeleteCustomerByIdUseCase deleteCustomerByIdUseCase(
            FindCustomerByIdUseCase findCustomerByIdUseCase,
            DeleteCustomerByIdAdapter deleteCustomerByIdAdapter
    ){
        return new DeleteCustomerByIdUseCase(findCustomerByIdUseCase, deleteCustomerByIdAdapter);
    }
}
