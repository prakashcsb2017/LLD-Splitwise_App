package dev.prakash.Splitwise_Jan26.Repository;

import dev.prakash.Splitwise_Jan26.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
}
