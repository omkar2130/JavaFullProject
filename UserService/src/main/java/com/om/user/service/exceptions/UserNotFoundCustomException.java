package com.om.user.service.exceptions;

public class UserNotFoundCustomException extends RuntimeException{

    public UserNotFoundCustomException(String msg){
        super(msg);
    }

}
