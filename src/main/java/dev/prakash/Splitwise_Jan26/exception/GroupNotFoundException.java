package dev.prakash.Splitwise_Jan26.exception;

public class GroupNotFoundException extends RuntimeException {
    public GroupNotFoundException(){}
    public GroupNotFoundException(String message){
        super(message);
    }
}
