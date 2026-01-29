package dev.prakash.Splitwise_Jan26.strategy;

import dev.prakash.Splitwise_Jan26.dto.UserExpenseCreateResponseDTO;
import dev.prakash.Splitwise_Jan26.dto.UserResponseDTO;
import dev.prakash.Splitwise_Jan26.model.*;
import dev.prakash.Splitwise_Jan26.model.constant.ExpenseType;

import java.util.*;

public class MinimumTransactionSettleUpStrategy implements SettleUpStartegy {
    @Override
    public List<Transaction> settleUp(Group group) {
        HashMap<User, Double> userSettleMap = new HashMap<>();
        for(Expense expense : group.getExpenses())
        {
            for(UserExpense userExpense : expense.getUserExpenses())
            {
                double currentAmount = 0;
                if(userSettleMap.containsKey(userExpense.getUser())){
                    currentAmount = userSettleMap.get(userExpense.getUser());
                }
                currentAmount += (userExpense.getExpenseType() == ExpenseType.PAID ? userExpense.getAmount() : -1*userExpense.getAmount());
                userSettleMap.put(userExpense.getUser(), currentAmount);
            }
        }

        //Now Create a min and maxHeap to find min transactions to settleup
        PriorityQueue<UserExpense> minHeap = new PriorityQueue<>(
                (u1, u2) -> Double.compare(u1.getAmount(), u2.getAmount())
        );
        PriorityQueue<UserExpense> maxHeap = new PriorityQueue<>(
                (u1, u2) -> Double.compare(u2.getAmount(), u1.getAmount())
        );
        UserExpense tmp = null;
        for(Map.Entry<User, Double> entry : userSettleMap.entrySet()){
            if(entry.getValue() < 0)
            {
                //Add in minHeap
                tmp = new UserExpense(entry.getKey(), -1*entry.getValue(), ExpenseType.OWED);
                minHeap.add(tmp);
            }
            else if(entry.getValue() > 0){
                //Add in maxHeap
                tmp = new UserExpense(entry.getKey(), entry.getValue(), ExpenseType.PAID);
                maxHeap.add(tmp);
            }else {// amount == 0 // no amount to get and no amount to receive. can add this directly in Transaction or leave it
                // Do nothing or just for record we can have a transaction which says user is settled already
                continue;
            }
        }
        List<Transaction> transactions = new ArrayList<>();
        while(!minHeap.isEmpty() && !maxHeap.isEmpty()){
            UserExpense borrower = minHeap.poll();
            UserExpense lender = maxHeap.poll();
            Transaction curTransaction = new Transaction();
            curTransaction.setBorrower(borrower.getUser());
            curTransaction.setLender(lender.getUser());
            double amountPaid = (borrower.getAmount() > lender.getAmount() ? lender.getAmount() : borrower.getAmount());
            double amountBalance = (borrower.getAmount() - lender.getAmount());
            if(amountBalance < 0){
                lender.setAmount(-1 * amountBalance);
                maxHeap.add(lender);
            }
            else if(amountBalance > 0){
                borrower.setAmount(amountBalance);
                minHeap.add(borrower);
            }
            //Create Transaction
            Transaction transaction = new Transaction();
            transaction.setLender(lender.getUser());
            transaction.setBorrower(borrower.getUser());
            transaction.setAmount(amountPaid);
            transactions.add(transaction);
        }
        return transactions;
    }
}
