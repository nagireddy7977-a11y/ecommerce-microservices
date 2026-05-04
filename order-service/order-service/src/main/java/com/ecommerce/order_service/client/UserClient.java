package com.ecommerce.order_service.client;


import com.ecommerce.order_service.dto.UserResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "userservice",
        url= "http://localhost:8080",
        fallbackFactory = UserClientFallbackFactory.class)

public interface UserClient {
    @GetMapping("/users/{id}")
    UserResponseDTO getUserById( @PathVariable Long id);
}
