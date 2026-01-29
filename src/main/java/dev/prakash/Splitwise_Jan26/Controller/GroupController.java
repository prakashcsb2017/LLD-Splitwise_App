package dev.prakash.Splitwise_Jan26.Controller;

import dev.prakash.Splitwise_Jan26.Service.GroupService;
import dev.prakash.Splitwise_Jan26.dto.GroupCreateRequestDTO;
import dev.prakash.Splitwise_Jan26.dto.GroupResponseDTO;
import dev.prakash.Splitwise_Jan26.dto.TransactionCreateResponseDTO;
import dev.prakash.Splitwise_Jan26.model.Group;
import dev.prakash.Splitwise_Jan26.model.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class GroupController {
    @Autowired
    private GroupService groupService;

    @PostMapping("/group")
    public ResponseEntity<Group> createGroup(@RequestBody GroupCreateRequestDTO requestDTO)
    {
        return ResponseEntity.ok(groupService.createGroup(requestDTO));
    }

    @GetMapping("/group/{id}")
    public ResponseEntity<GroupResponseDTO> getGroupById(@PathVariable("id") int id ){
        return ResponseEntity.ok(new GroupResponseDTO(groupService.findById(id)));
    }

    @GetMapping("/group/{group_id}/settle")
    public ResponseEntity<List<TransactionCreateResponseDTO>> settleGroup(@PathVariable("group_id") int groupId){
        List<Transaction> transactions = groupService.settleByGroupId(groupId);
        //Create Transaction Response DTO
        // Send List of TransactionResponseDTO
        List<TransactionCreateResponseDTO> finalTransactions = new ArrayList<>();
        for(Transaction transaction : transactions){
            TransactionCreateResponseDTO transactionCreateResponseDTO = new TransactionCreateResponseDTO(transaction);
            finalTransactions.add(transactionCreateResponseDTO);
        }
        return ResponseEntity.ok(finalTransactions);
    }
}
