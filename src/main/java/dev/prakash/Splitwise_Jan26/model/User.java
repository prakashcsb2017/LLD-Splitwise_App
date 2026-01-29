package dev.prakash.Splitwise_Jan26.model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity(name = "SPLITWISE_USERS")
public class User extends BaseModel{
    private String name;
    private String email;
    private String password;
    // Now comes the relationship part
    // User has relationship with : Group, Expense, Transaction
    @ManyToMany(mappedBy = "users")
    private List<Group> groups;
    //@ManyToMany
    //private List<Expense> expenses;
    //@ManyToMany
    //private List<Transaction> transactions;
}
