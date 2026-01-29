package dev.prakash.Splitwise_Jan26.dto;

import dev.prakash.Splitwise_Jan26.model.Group;
import dev.prakash.Splitwise_Jan26.model.User;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserResponseDTO {
    private int id;
    private String name;
    private String email;
    public UserResponseDTO(User u) {
        this.setName(u.getName());
        this.setEmail(u.getEmail());
        this.setId(u.getId());
        //Add group info
    }
}
