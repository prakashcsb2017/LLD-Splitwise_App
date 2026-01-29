package dev.prakash.Splitwise_Jan26.Service;

import dev.prakash.Splitwise_Jan26.Repository.ExpenseRepository;
import dev.prakash.Splitwise_Jan26.dto.ExpenseCreateRequestDTO;
import dev.prakash.Splitwise_Jan26.dto.UserExpenseCreateRequestDTO;
import dev.prakash.Splitwise_Jan26.model.Expense;
import dev.prakash.Splitwise_Jan26.model.UserExpense;
import dev.prakash.Splitwise_Jan26.model.constant.ExpenseType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
public class ExpenseService {
    @Autowired
    private ExpenseRepository expenseRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private UserExpenseService userExpenseService;
    @Autowired
    private GroupService groupService;

    public Expense createExpense(ExpenseCreateRequestDTO requestDTO, int groupId){
        Expense expense = new Expense();
        expense.setDescription(requestDTO.getDescription());
        expense.setAmount(requestDTO.getAmount());
        expense.setAddedBy(userService.findById(requestDTO.getAddedById()));
        expense.setUserExpenses(new ArrayList<>());
        for(UserExpenseCreateRequestDTO uExp : requestDTO.getUserExpenses()){
            expense.getUserExpenses().add(userExpenseService.createUserExpense(uExp));
        }
        Expense savedExpense = expenseRepository.save(expense);
        groupService.addExpense(expense, groupId);
        return savedExpense;
    }

    public List<Expense> findExpenseByGroupId(int group_id){
        List<Expense> expenses = new ArrayList<>();
        for(Expense expense : expenseRepository.findByGroupId(group_id))
        {
            List<UserExpense> userExpenses = userExpenseService.findUserExpenseByExpenseId(expense.getId());
            /*System.out.println("Expense " + expense.getId() + ": ");
            for(UserExpense userExpense : userExpenses)
            {
                System.out.println("user: " + userExpense.getUser().getId() + " amount: " + userExpense.getAmount() + " type: " + (userExpense.getExpenseType() == ExpenseType.PAID ? "PAID" : "OWED"));
            }*/
            expense.setUserExpenses(userExpenses);
            expenses.add(expense);

        }
        return expenses;
    }
}
