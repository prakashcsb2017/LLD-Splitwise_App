package dev.prakash.Splitwise_Jan26.dto;

import dev.prakash.Splitwise_Jan26.model.Expense;
import dev.prakash.Splitwise_Jan26.model.User;
import dev.prakash.Splitwise_Jan26.model.UserExpense;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class ExpenseCreateResponseDTO {
    private String description;
    private double amount;
    private UserResponseDTO addedBy;
    private List<UserExpenseCreateResponseDTO> userExpenses;
    public ExpenseCreateResponseDTO(Expense expense){
        this.description = expense.getDescription();
        this.amount = expense.getAmount();
        this.addedBy = new UserResponseDTO(expense.getAddedBy());
        this.userExpenses = new ArrayList<>();
        for(UserExpense userExpense : expense.getUserExpenses())
        {
            userExpenses.add(new UserExpenseCreateResponseDTO(userExpense));
        }
    }
}
