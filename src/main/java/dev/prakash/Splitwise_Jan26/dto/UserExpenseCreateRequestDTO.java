package dev.prakash.Splitwise_Jan26.dto;

import dev.prakash.Splitwise_Jan26.model.constant.ExpenseType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserExpenseCreateRequestDTO {
    private Integer userId;
    private double amount;
    private Integer expenseType;
}
