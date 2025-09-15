package org.example.raulcruzevaluation.utils.validator;

public class Validator {


    public static void validateInt(int id, String message){
        if(id < 0){
            throw new IllegalArgumentException(message);
        }
    }
}
