package dev.prakash.Splitwise_Jan26.dto;

import dev.prakash.Splitwise_Jan26.model.UserExpense;
import dev.prakash.Splitwise_Jan26.model.constant.ExpenseType;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserExpenseCreateResponseDTO {
    private UserResponseDTO user;
    private double amount;
    private String expenseType;
    public UserExpenseCreateResponseDTO(UserExpense userExpense){
        this.user = new UserResponseDTO(userExpense.getUser());
        this.amount = userExpense.getAmount();
        if(userExpense.getExpenseType() == ExpenseType.PAID)
            this.expenseType = "PAID";
        else
            this.expenseType = "OWED";
    }
    public UserExpenseCreateResponseDTO(UserResponseDTO userResponseDTO, double amount){
        this.user = userResponseDTO;
        this.amount = amount;
    }
}
