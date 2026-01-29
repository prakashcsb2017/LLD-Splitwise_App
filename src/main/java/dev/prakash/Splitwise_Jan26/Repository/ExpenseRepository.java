package dev.prakash.Splitwise_Jan26.Repository;

import dev.prakash.Splitwise_Jan26.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Integer> {
    @Query(value = "SELECT * FROM splitwise_expenses AS e WHERE e.group_id = :groupId", nativeQuery = true)
    public List<Expense> findByGroupId(@Param("groupId")int groupId);
}
