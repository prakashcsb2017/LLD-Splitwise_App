package dev.prakash.Splitwise_Jan26.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ExpenseCreateRequestDTO {
    private String description;
    private double amount;
    private Integer addedById;
    private List<UserExpenseCreateRequestDTO> userExpenses;
    private Integer groupId;
}
