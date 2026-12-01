package com.kl.apiclientcpfkafka.adapters.out.repository;

import com.kl.apiclientcpfkafka.adapters.out.repository.entity.CustomerEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends MongoRepository<CustomerEntity, String> {
}
