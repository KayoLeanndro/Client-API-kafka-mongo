package com.kl.apiclientcpfkafka.application.core.usecase;

import com.kl.apiclientcpfkafka.application.ports.in.DeleteCustomerByIdInputPort;
import com.kl.apiclientcpfkafka.application.ports.in.FindCustomerByIdInputPort;
import com.kl.apiclientcpfkafka.application.ports.out.DeleteCustomerByIdOutputPort;
import org.springframework.stereotype.Service;

@Service
public class DeleteCustomerByIdUseCase implements DeleteCustomerByIdInputPort {

    private final FindCustomerByIdInputPort findCustomerByIdInputPort;

    private final DeleteCustomerByIdOutputPort deleteCustomerByIdOutputPort;

    public DeleteCustomerByIdUseCase(FindCustomerByIdInputPort findCustomerByIdInputPort,
                                     DeleteCustomerByIdOutputPort deleteCustomerByIdOutputPort) {
        this.findCustomerByIdInputPort = findCustomerByIdInputPort;
        this.deleteCustomerByIdOutputPort = deleteCustomerByIdOutputPort;
    }

    @Override
    public void delete(String customerId){
        findCustomerByIdInputPort.findCustomerById(customerId);
        deleteCustomerByIdOutputPort.delete(customerId);
    }
}
