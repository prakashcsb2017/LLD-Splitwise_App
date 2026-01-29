package dev.prakash.Splitwise_Jan26.model;

import dev.prakash.Splitwise_Jan26.model.constant.ExpenseType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class UserExpense extends BaseModel{
    @ManyToOne
    private User user;
    private double amount;

    @Enumerated(value = EnumType.STRING)
    private ExpenseType expenseType;
    public UserExpense(User user, double amount, ExpenseType type){
        this.user = user;
        this.amount = amount;
        this.expenseType = type;
    }
    public UserExpense(){
        this.user = null;
        this.amount = 0.0;
        this.expenseType = ExpenseType.INVALID;
    }
}
