package com.ecommerce.api_gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallbackController {
    @GetMapping("/fallback/users")
    public Mono<String> userFallbaack(){
        return Mono.just("User Service is down, Please try later");
    }
    @GetMapping("/fallback/orders")
    public Mono<String> orderFallbaack(){
        return Mono.just("Order Service is down, Please try later");
    }
}
