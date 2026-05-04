package com.ecommerce.order_service.client;

import com.ecommerce.order_service.dto.UserResponseDTO;
import com.ecommerce.order_service.exception.UserNotFoundException;
import feign.FeignException;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class UserClientFallbackFactory implements FallbackFactory<UserClient> {


    @Override
    public UserClient create(Throwable cause) {
        return new UserClient() {
            @Override
            public UserResponseDTO getUserById(Long id) {
                System.out.println(" FALLBACK TRIGGERED: "+cause);
                Throwable root=cause;
                while (root.getCause()!=null){
                    root=root.getCause();
                }
                if(root instanceof FeignException.NotFound){
                    throw new UserNotFoundException("User not found with id: "+id);
                }else if(root instanceof feign.FeignException) {
                    throw new RuntimeException("User service error: "+root.getMessage());
                }else {

                    throw new RuntimeException("User service is down. Try later..");
                }
            }
        };
    }
}

