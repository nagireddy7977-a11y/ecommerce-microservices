package com.ecommerce.order_service.service;

import com.ecommerce.order_service.client.UserClient;
import com.ecommerce.order_service.dto.OrderRequestDTO;
import com.ecommerce.order_service.dto.OrderResponseDTO;
import com.ecommerce.order_service.dto.UserResponseDTO;
import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.exception.UserNotFoundException;
import com.ecommerce.order_service.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@Slf4j

public class OrderService {
    private final OrderRepository repo;
    //private final RestTemplate restTemplate;
    private final UserClient userClient;

    public OrderService(OrderRepository repo, UserClient userClient) {
        this.repo = repo;
        this.userClient = userClient;
       // this.restTemplate = restTemplate;
    }

    public void validateUser(Long id){

    //     UserResponseDTO user=userClient.getUserById(id);

           UserResponseDTO user=userClient.getUserById(id);
            if(user==null) {
                throw new UserNotFoundException("User not found with id: " + id);
            }


      }


    public OrderResponseDTO createOrder(OrderRequestDTO dto){
        log.info("Create Order");
        //    try {
//        String url = "http://localhost:8080/users/" + dto.getUserId();
//        UserResponseDTO user = restTemplate.getForObject(url, UserResponseDTO.class);
//        if (url == null) {
//            throw new UserNotFoundException("User not found with id: "+dto.getUserId());
//        }
//    }catch (Exception e){
//        throw  new UserNotFoundException("User Not Found with id "+dto.getUserId());
//    }
        validateUser(dto.getUserId());
        log.info("User found with id: {}",dto.getUserId());
        Order order=new Order();
        order.setUserId(dto.getUserId());
        order.setProduct(dto.getProduct());
        order.setAmount(dto.getAmount());

        Order saved=repo.save(order);
        log.info("Order saved successfully");
        return  new OrderResponseDTO(
                saved.getId(),
                saved.getUserId(),
                saved.getProduct(),
                saved.getAmount()
                );
    }

    public List<OrderResponseDTO> getAllOrders(){
        log.info("All orders calling..");
        List<Order> orders=repo.findAll();

        return orders.stream()
                .map(order ->
                        new OrderResponseDTO(
                                order.getId(),
                                order.getUserId(),
                                order.getProduct(),
                                order.getAmount()
                        )
                ).toList();
    }
    public OrderResponseDTO getOrderById(Long id){
        log.info("Get Order by id: {}",id);
        Order order=repo.findById(id)
                .orElseThrow(()->new RuntimeException("Order not found with id: "+id));
        return  new OrderResponseDTO(
                order.getId(),
                order.getUserId(),
                order.getProduct(),
                order.getAmount()
        );
    }
}
