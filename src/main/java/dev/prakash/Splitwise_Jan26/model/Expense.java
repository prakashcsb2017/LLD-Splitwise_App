package dev.prakash.Splitwise_Jan26.model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity(name = "SPLITWISE_EXPENSES")
public class Expense extends BaseModel {
    private String description;
    private double amount;
    @ManyToOne
    private User addedBy;
    @OneToMany
    @JoinColumn(name = "expense_id")
    private List<UserExpense> userExpenses;
}

/*
  There are 2 types of relationship between Expense -- User
  1. Owner
        Expense --- User = An expense can be added by 1 owner but a user can add many expenses
                         @ManyToOne
  2. Member
        Expense --- User = An expense can have many user members. Also, a user can be member to many Expenses
                         @ManyToMany

   Two entries need to maintained.
   1. PaidBy: <A, 100rs> <B, 100rs> <C, 200rs>
   2. OwedBy: <A, 100rs> <B, 100rs> <C, 50rs>
   How to store this info ??
   Approach 1: User: [paid-amount, owed_amount] {HashMap}

   Approach 2: List of UserExpenses..
   {
      {A, 100, PAID},
      {B, 100, PAID},
      {C, 100, OWED},
      {D, 200, PAID},
      {A,  50, OWED}
   }
*/
