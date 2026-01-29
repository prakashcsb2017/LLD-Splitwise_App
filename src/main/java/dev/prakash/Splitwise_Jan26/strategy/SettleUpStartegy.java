package dev.prakash.Splitwise_Jan26.strategy;

import dev.prakash.Splitwise_Jan26.model.Group;
import dev.prakash.Splitwise_Jan26.model.Transaction;

import java.util.List;

public interface SettleUpStartegy {
    public List<Transaction> settleUp(Group group);
}
