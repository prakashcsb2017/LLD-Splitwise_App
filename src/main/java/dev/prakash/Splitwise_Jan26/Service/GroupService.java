package dev.prakash.Splitwise_Jan26.Service;

import dev.prakash.Splitwise_Jan26.Repository.GroupRepository;
import dev.prakash.Splitwise_Jan26.dto.ExpenseCreateRequestDTO;
import dev.prakash.Splitwise_Jan26.dto.GroupCreateRequestDTO;
import dev.prakash.Splitwise_Jan26.exception.GroupNotFoundException;
import dev.prakash.Splitwise_Jan26.model.Expense;
import dev.prakash.Splitwise_Jan26.model.Group;
import dev.prakash.Splitwise_Jan26.model.Transaction;
import dev.prakash.Splitwise_Jan26.model.User;
import dev.prakash.Splitwise_Jan26.strategy.MinimumTransactionSettleUpStrategy;
import dev.prakash.Splitwise_Jan26.strategy.SettleUpStartegy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GroupService {
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private TransactionService transactionService;
    public Group createGroup(GroupCreateRequestDTO groupCreateRequestDTO){
        Group group = new Group();
        group.setName(groupCreateRequestDTO.getName());
        group.setTotalAmountSpend(0);
        group.setCreatedBy(userService.findById(groupCreateRequestDTO.getCreatedBy()));
        List<User> members = new ArrayList<>();
        for(Integer id : groupCreateRequestDTO.getMembers()){
            User member = userService.findById(id);
            members.add(member);
        }

        group.setUsers(members);
        return groupRepository.save(group);
    }

    public Group findById(int id){
        return groupRepository.findById(id).orElseThrow(
                () -> new GroupNotFoundException("Group with id: " + id + " not found")
        );
    }
    public Group addExpense(Expense expense, int group_id){
        Group group = findById(group_id);
        group.setTotalAmountSpend(group.getTotalAmountSpend() + expense.getAmount());
        if(group.getExpenses() == null){
            group.setExpenses(new ArrayList<>());
        }
        group.getExpenses().add(expense);
        return groupRepository.save(group);
    }

    public List<Transaction> settleByGroupId(int groupId){
        SettleUpStartegy startegy = new MinimumTransactionSettleUpStrategy();
        Group group = findById(groupId);
        // By default mapping is LAZY fetch so even though Group entity is owner of Group -> expenses relationship
        // JPA doesn't fetch expenses data by default. There are two ways :
        /*
            1. If you want automatically. i.e., when you fetch group data expense data should come too. Then
               @OneToMany(fetch = FetchType.EAGER) needs to be added on owner side
            2. If you don't want always expenses data to be loaded by default, then you can do
               group.getExpenses() This internally lets JPA fires a query in expenses column and get all expenses where group id matches this group entity
               SELECT * FROM splitwise_expenses WHERE group_id = group.getId()
            Note:
             - this is similar in ManyToMany relationship but here fetch can happen even from inverse side
               Because, from non-owner entity is aware of the relationship via @ManyToMany(mappedBy = "groups")
             - in ManyToOne, Only owner side knows about relationship if you donot specify @OneToMany on other side.
               Therefore, if non-owner doesn't know about relationship fetch can happen only from owner side.
         */
        //These below is not needed as while settling up it will call group.expenses() and expense.getUserExpenses()
        //no need here
        //group.getExpenses();
        //group.getUsers();
        return transactionService.save(startegy.settleUp(group));
    }
}
