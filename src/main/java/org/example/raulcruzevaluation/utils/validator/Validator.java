package org.example.raulcruzevaluation.utils.validator;

public class Validator {

    public static void validateInt(Integer id, String message){
        if(id < 0){
            throw new IllegalArgumentException(message);
        }
    }
}
