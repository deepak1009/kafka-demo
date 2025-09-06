package com.example.webflux_practice.router;

import com.example.webflux_practice.handler.CustomerHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class RouterConfig {

    private final CustomerHandler handler;

    public RouterConfig(CustomerHandler handler) {
        this.handler = handler;
    }

    @Bean
    public RouterFunction<ServerResponse>routerFunction(){
        return RouterFunctions.route()
                .GET("/router/allCustomers", handler::getAllCustomers)
                .POST("/router/addCustomer", handler::addCustomer)
                .build();
    }

}
