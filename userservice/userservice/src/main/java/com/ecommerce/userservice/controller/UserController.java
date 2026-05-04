package com.ecommerce.userservice.controller;


import com.ecommerce.userservice.dto.UserDTO;
import com.ecommerce.userservice.dto.UserResponseDTO;
import com.ecommerce.userservice.entity.User;
import com.ecommerce.userservice.service.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Slf4j
public class UserController {
    private final UserService service;


    public UserController(UserService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@Valid @RequestBody UserDTO dto){
        log.info("API called : create User");
        return ResponseEntity.ok(service.create(dto));
    }
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAll(){
        log.info("API called: find all users");
        List<UserResponseDTO> users=service.getAll();
        return ResponseEntity.ok(users);
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getById(@PathVariable Long id){
        log.info("API called: get user by id {}",id);
        return ResponseEntity.ok(service.getById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateById(@PathVariable Long id, @Valid @RequestBody UserDTO dto){
        log.info("API called: Update user {}",id);
        return ResponseEntity.ok(service.updateById(id,dto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity deleteUserById(@PathVariable Long id){
        log.info("API called: delete user with id: {}",id);
        service.deleteUserById(id);
        return ResponseEntity.ok("User deleted successfully");
    }
}
