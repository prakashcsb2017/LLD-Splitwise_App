package dev.prakash.Splitwise_Jan26.Repository;

import dev.prakash.Splitwise_Jan26.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
