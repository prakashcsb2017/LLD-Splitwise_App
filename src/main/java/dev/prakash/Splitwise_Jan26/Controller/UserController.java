package dev.prakash.Splitwise_Jan26.Controller;


import dev.prakash.Splitwise_Jan26.Service.UserService;
import dev.prakash.Splitwise_Jan26.dto.UserResponseDTO;
import dev.prakash.Splitwise_Jan26.exception.UserNotFoundException;
import dev.prakash.Splitwise_Jan26.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/user")
    public ResponseEntity<User> createUser(@RequestBody User user){
        return ResponseEntity.ok(userService.save(user));
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers(){
        List<UserResponseDTO> users = new ArrayList<>();
        for(User u : userService.findAll()){
            users.add(new UserResponseDTO(u));
        }
        return ResponseEntity.ok(users);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable("id") int id){
        return ResponseEntity.ok(new UserResponseDTO(userService.findById(id)));
    }
}
