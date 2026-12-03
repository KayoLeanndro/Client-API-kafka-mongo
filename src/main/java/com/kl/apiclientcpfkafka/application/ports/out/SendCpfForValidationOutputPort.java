package com.kl.apiclientcpfkafka.application.ports.out;

public interface SendCpfForValidationOutputPort {

    void send(String cpf);

}
