package com.example.loveguru;



public class AgeInvalidException extends RuntimeException {

    public String getMessage(){
        return "You are Under age ";
    }

}

