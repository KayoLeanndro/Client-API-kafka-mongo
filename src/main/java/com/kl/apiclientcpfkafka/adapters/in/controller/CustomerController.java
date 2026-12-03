package com.kl.apiclientcpfkafka.adapters.in.controller;

import com.kl.apiclientcpfkafka.adapters.in.controller.mapper.CustomerMapper;
import com.kl.apiclientcpfkafka.adapters.in.controller.request.CustomerRequest;
import com.kl.apiclientcpfkafka.adapters.in.controller.response.CustomerResponse;
import com.kl.apiclientcpfkafka.application.core.domain.Customer;
import com.kl.apiclientcpfkafka.application.ports.in.DeleteCustomerByIdInputPort;
import com.kl.apiclientcpfkafka.application.ports.in.FindCustomerByIdInputPort;
import com.kl.apiclientcpfkafka.application.ports.in.InsertCustomerInputPort;
import com.kl.apiclientcpfkafka.application.ports.in.UpdateCustomerInputPort;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/customers")
public class CustomerController {

    @Autowired
    private InsertCustomerInputPort insertCustomerInputPort;

    @Autowired
    private FindCustomerByIdInputPort findCustomerByIdInputPort;

    @Autowired
    private UpdateCustomerInputPort updateCustomerInputPort;

    @Autowired
    private DeleteCustomerByIdInputPort deleteCustomerByIdInputPort;

    @Autowired
    private CustomerMapper customerMapper;

    @PostMapping
    public ResponseEntity<Void> insert(@Valid @RequestBody CustomerRequest customerRequest) {
        var customer = customerMapper.toCustomer(customerRequest);
        insertCustomerInputPort.insert(customer, customerRequest.getZipCode());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> find(@PathVariable String customerId){

       return findCustomerByIdInputPort.findCustomerById(customerId)
               .map(customerMapper::toCustomerResponse)
               .map(ResponseEntity::ok)
               .orElse(ResponseEntity.notFound().build());

    }

    @PutMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> update(@PathVariable String customerId,
                                                   @Valid @RequestBody CustomerRequest customerRequest){
        Customer customer = customerMapper.toCustomer(customerRequest);
        customer.setId(customerId);
        updateCustomerInputPort.update(customer, customerRequest.getZipCode());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> delete(@PathVariable String customerId){

        deleteCustomerByIdInputPort.delete(customerId);

        return ResponseEntity.ok().build();
    }


}
