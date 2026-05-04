package com.ecommerce.userservice.service;


import com.ecommerce.userservice.dto.UserDTO;
import com.ecommerce.userservice.dto.UserResponseDTO;
import com.ecommerce.userservice.entity.User;
import com.ecommerce.userservice.exception.UserNotFoundException;
import com.ecommerce.userservice.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public UserResponseDTO create(UserDTO dto){
        log.info("Created user: {}",dto.getName());
        User user=new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        User saved=repo.save(user);
        return  new UserResponseDTO(
                saved.getId(),saved.getName(),saved.getEmail()
        );
    }
    public List<UserResponseDTO> getAll(){
        log.info("Fetching all users");
        List<User> users=repo.findAll();

        return users.stream()
                .map(user-> new UserResponseDTO(
                        user.getId(),
                        user.getName(),
                        user.getEmail()
                )).toList();
    }
    public UserResponseDTO getById(Long id){
        log.info("Fetching user with id: {}",id);
        User user=repo.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User not found with id: "+id));
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
    public UserResponseDTO updateById(Long id, UserDTO dto){
        log.info("Updating user with id: {}",id);
        User user=repo.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User not found"));
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        User updated=repo.save(user);
        return new UserResponseDTO(
                updated.getId(),
                updated.getName(),
                updated.getEmail()
        );
    }
    public void deleteUserById(Long id){
        log.info("Deleting User with id: {}",id);
        User user=repo.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User not found"));
        repo.delete(user);
        log.info("User deleted successfully with id: {}",id);
    }
}
