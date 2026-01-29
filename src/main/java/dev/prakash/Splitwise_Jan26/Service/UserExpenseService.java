package dev.prakash.Splitwise_Jan26.Service;

import dev.prakash.Splitwise_Jan26.Repository.UserExpenseRepository;
import dev.prakash.Splitwise_Jan26.dto.UserExpenseCreateRequestDTO;
import dev.prakash.Splitwise_Jan26.model.UserExpense;
import dev.prakash.Splitwise_Jan26.model.constant.ExpenseType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserExpenseService {
    @Autowired
    private UserExpenseRepository userExpenseRepository;
    @Autowired
    private UserService userService;

    public UserExpense createUserExpense(UserExpenseCreateRequestDTO requestDTO){
        UserExpense userExpense = new UserExpense();
        userExpense.setUser(userService.findById(requestDTO.getUserId()));
        userExpense.setAmount(requestDTO.getAmount());
        if(requestDTO.getExpenseType() == 1){
            userExpense.setExpenseType(ExpenseType.PAID);
        }
        else{
            userExpense.setExpenseType(ExpenseType.OWED);
        }
        return userExpenseRepository.save(userExpense);
    }

    public List<UserExpense> findUserExpenseByExpenseId(int expenseId){
        return userExpenseRepository.findByExpenseId(expenseId);
    }
}
