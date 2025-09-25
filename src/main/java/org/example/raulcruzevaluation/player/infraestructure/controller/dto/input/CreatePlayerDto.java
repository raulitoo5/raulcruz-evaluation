package org.example.raulcruzevaluation.player.infraestructure.controller.dto.input;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreatePlayerDto {

    @NotBlank(message = Messages.NOMBRE_NOT_NULL)
    private String name;

    @NotBlank(message = Messages.APELLIDOS_NOT_NULL)
    private String surnames;

    @NotNull(message = Messages.EDAD_NOT_NULL)
    @Positive
    private int age;

    @Email( message = Messages.INCORRECT_EMAIL_FORMAT)
    @NotBlank(message = Messages.EMAIL_NOT_NULL)
    private String email;

    private Team team;
    private List<String> position;
}
