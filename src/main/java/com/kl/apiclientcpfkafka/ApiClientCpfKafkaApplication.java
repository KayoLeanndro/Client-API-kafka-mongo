package com.kl.apiclientcpfkafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ApiClientCpfKafkaApplication {

	static void main(String[] args) {
		SpringApplication.run(ApiClientCpfKafkaApplication.class, args);
	}

}
