package com.nextu.fileshare.Exceptions;

public class AccountAlreadyExists extends RuntimeException{

    public AccountAlreadyExists(String message){
        super(message);
    }
}
