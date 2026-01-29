package dev.prakash.Splitwise_Jan26.Controller;

import dev.prakash.Splitwise_Jan26.Service.ExpenseService;
import dev.prakash.Splitwise_Jan26.Service.GroupService;
import dev.prakash.Splitwise_Jan26.dto.ExpenseCreateRequestDTO;
import dev.prakash.Splitwise_Jan26.dto.ExpenseCreateResponseDTO;
import dev.prakash.Splitwise_Jan26.model.Expense;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ExpenseController {
    @Autowired
    private ExpenseService expenseService;
    @Autowired
    private GroupService groupService;

    @PostMapping("/expense/{group_id}")
    public ResponseEntity<ExpenseCreateResponseDTO> createExpenseInGroup(@RequestBody ExpenseCreateRequestDTO requestDTO, @PathVariable("group_id") int group_id){
        Expense expense = expenseService.createExpense(requestDTO, group_id);
        groupService.addExpense(expense, group_id);
        return ResponseEntity.ok(new ExpenseCreateResponseDTO(expense));
    }

    @GetMapping("/expense/{group_id}")
    public ResponseEntity<List<ExpenseCreateResponseDTO>> getExpensesByGroupId(@PathVariable("group_id") int group_id){
        List<ExpenseCreateResponseDTO> expenses = new ArrayList<>();
        for(Expense expense : expenseService.findExpenseByGroupId(group_id))
        {
            expenses.add(new ExpenseCreateResponseDTO(expense));
        }
        return ResponseEntity.ok(expenses);
    }

}
