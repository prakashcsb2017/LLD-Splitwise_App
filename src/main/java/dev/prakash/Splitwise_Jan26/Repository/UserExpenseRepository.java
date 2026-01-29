package dev.prakash.Splitwise_Jan26.Repository;

import dev.prakash.Splitwise_Jan26.model.UserExpense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserExpenseRepository extends JpaRepository<UserExpense, Integer> {
    @Query(value = "SELECT * FROM user_expense AS e WHERE e.expense_id = :expenseId", nativeQuery = true)
    public List<UserExpense> findByExpenseId(@Param("expenseId") int expenseId);
}
