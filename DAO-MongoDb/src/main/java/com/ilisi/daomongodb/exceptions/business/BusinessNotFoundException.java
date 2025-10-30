package com.ilisi.daomongodb.exceptions.business;

public class BusinessNotFoundException extends RuntimeException{
    public BusinessNotFoundException(String message){
        super(message);
    }
}
