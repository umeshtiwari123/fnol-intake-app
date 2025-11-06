package com.axa.xl.data.intake.exception;

public class ResourceNotFoundExceptionConstructor extends RuntimeException{

    public ResourceNotFoundExceptionConstructor(String message, Throwable cause){
        super(message, cause);
    }
}
