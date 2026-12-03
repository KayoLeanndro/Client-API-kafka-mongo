package com.kl.apiclientcpfkafka.application.exceptions;

public class ObjectNotFoundException extends RuntimeException{

    public ObjectNotFoundException(final String id){
        super("Object with id " + id + " Not Found");
    }

}
