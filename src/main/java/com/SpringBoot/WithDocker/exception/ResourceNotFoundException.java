package com.SpringBoot.WithDocker.exception;

public class ResourceNotFoundException extends  RuntimeException{

    public ResourceNotFoundException(String m){
        super(m);
    }

}
