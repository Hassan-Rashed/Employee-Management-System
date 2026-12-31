package com.example.EmployeeMangementSystem.shared;

import lombok.AllArgsConstructor;
import lombok.Getter;


public class ResourceNotFound extends RuntimeException{
    private final int code;


    public ResourceNotFound (String message){
        super(message);
         code = 404;
    }


}
