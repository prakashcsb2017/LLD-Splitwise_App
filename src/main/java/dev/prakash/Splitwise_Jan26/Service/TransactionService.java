package dev.prakash.Splitwise_Jan26.Service;

import dev.prakash.Splitwise_Jan26.Repository.TransactionRepository;
import dev.prakash.Splitwise_Jan26.model.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;
    public List<Transaction> save(List<Transaction> transactions){
        return transactionRepository.saveAll(transactions);
    }
}
