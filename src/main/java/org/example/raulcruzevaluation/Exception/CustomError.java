package org.example.raulcruzevaluation.Exception;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class CustomError {
    @JsonProperty("timestamp")
    private LocalDateTime timestamp;

    @JsonProperty("httpCode")
    private int httpCode;

    @JsonProperty("message")
    private String message;

    public CustomError(int httpCode, String message){
        this.httpCode = httpCode;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}

