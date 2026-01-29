package dev.prakash.Splitwise_Jan26.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity(name = "SPLITWISE_GROUPS")
public class Group extends BaseModel{
    private String name;
    @ManyToOne
    private User createdBy;
    private double totalAmountSpend;
    @ManyToMany
    @JoinTable(
            name = "Splitwise_user_group",
            joinColumns = @JoinColumn(name = "group_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User> users;
    @OneToMany
    @JoinColumn(name = "group_id")
    private List<Expense> expenses;
    @OneToMany
    @JoinColumn(name = "group_id")
    private List<Transaction> transactions;
}

/*
  There are 2 types of relationship between Group -- User
  1. Owner
        Group --- User = A group can have 1 owner but a use can be owner of many groups
                         @ManyToOne
  2. Member
        Group --- User = A group can have many user members. Also, a user can be member to many Groups
                         @ManyToMany
*/
