package dev.prakash.Splitwise_Jan26.Service;

import dev.prakash.Splitwise_Jan26.Repository.UserRepository;
import dev.prakash.Splitwise_Jan26.dto.UserResponseDTO;
import dev.prakash.Splitwise_Jan26.exception.UserNotFoundException;
import dev.prakash.Splitwise_Jan26.model.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User save(User user){
        return userRepository.save(user);
    }

    public User findById(int id) {
        return  userRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException("User with id: " + id + " not found.")
        );
    }

    public List<User> findAll(){
        return userRepository.findAll();
    }
}
