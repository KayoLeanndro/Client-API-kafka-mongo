package com.kl.apiclientcpfkafka.application.ports.out;

public interface DeleteCustomerByIdOutputPort {
    void delete(String customerId);
}
