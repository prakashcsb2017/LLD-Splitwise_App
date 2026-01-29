package dev.prakash.Splitwise_Jan26.dto;

import dev.prakash.Splitwise_Jan26.model.Expense;
import dev.prakash.Splitwise_Jan26.model.Group;
import dev.prakash.Splitwise_Jan26.model.Transaction;
import dev.prakash.Splitwise_Jan26.model.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class GroupResponseDTO {
    private String name;
    private UserResponseDTO createdBy;
    private double totalAmountSpend;
    private List<Integer> users;
    private List<Expense> expenses;
    private List<Transaction> transactions;
    public GroupResponseDTO(Group group){
        this.name = group.getName();
        this.createdBy = new UserResponseDTO(group.getCreatedBy());
        this.totalAmountSpend = group.getTotalAmountSpend();
        this.users = new ArrayList<>();
        for(User u : group.getUsers()){
            this.users.add(u.getId());
        }
        // Add expenses in format too
        this.expenses = null;

        //Add transactions in format too
        this.transactions = null;
    }
}
