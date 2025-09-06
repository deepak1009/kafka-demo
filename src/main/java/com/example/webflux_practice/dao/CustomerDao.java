package com.example.webflux_practice.dao;


import com.example.webflux_practice.model.Customer;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Component;

@Component
public interface CustomerDao extends ReactiveMongoRepository<Customer,String> {
}
