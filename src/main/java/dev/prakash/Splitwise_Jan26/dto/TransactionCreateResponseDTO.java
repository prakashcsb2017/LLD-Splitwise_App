package dev.prakash.Splitwise_Jan26.dto;

import dev.prakash.Splitwise_Jan26.model.Transaction;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionCreateResponseDTO {
    private UserResponseDTO borrower;
    private UserResponseDTO lender;
    private double amount;
    public TransactionCreateResponseDTO(Transaction transaction){
        this.borrower = new UserResponseDTO(transaction.getBorrower());
        this.lender = new UserResponseDTO(transaction.getLender());
        this.amount = transaction.getAmount();
    }
}

