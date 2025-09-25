package org.example.raulcruzevaluation.player.infraestructure.controller.dto.input;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.team.domain.Team;
import org.example.raulcruzevaluation.utils.Messages;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePlayerDto {

    private String name;
    private String surnames;

    @Positive
    private Integer age;

    @Email( message = Messages.INCORRECT_EMAIL_FORMAT)
    private String email;

    private Team team;
    private List<String> position;
}
