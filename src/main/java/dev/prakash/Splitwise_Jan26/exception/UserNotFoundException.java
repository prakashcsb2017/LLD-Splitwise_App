package dev.prakash.Splitwise_Jan26.exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(){}
    public UserNotFoundException(String message){
        super(message);
    }
}
