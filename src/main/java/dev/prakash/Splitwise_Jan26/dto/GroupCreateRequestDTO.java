package dev.prakash.Splitwise_Jan26.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class GroupCreateRequestDTO {
    private String name;
    private int createdBy;
    private List<Integer> members;
}
