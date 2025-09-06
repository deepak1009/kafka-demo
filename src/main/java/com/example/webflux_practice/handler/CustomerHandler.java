package com.example.webflux_practice.handler;

import com.example.webflux_practice.dao.CustomerDao;
import com.example.webflux_practice.model.Customer;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CustomerHandler {

    private final CustomerDao dao;

    public CustomerHandler(CustomerDao dao) {
        this.dao = dao;
    }

    public Mono<ServerResponse> getAllCustomers(ServerRequest request){
        Flux<Customer> customerFlux = dao.findAll();

        return ServerResponse.ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(customerFlux,Customer.class);
    }



    public Mono<ServerResponse> addCustomer(ServerRequest request){
        Mono<Customer> customerMono = request.bodyToMono(Customer.class);

        return customerMono
                .flatMap(dao::save)
                .flatMap(savedCustomer ->
                        ServerResponse.ok()
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(savedCustomer)
                );

    }
}
