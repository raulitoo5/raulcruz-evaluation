package org.example.raulcruzevaluation.player.infraestructure.controller.dto.input;

import jakarta.validation.constraints.Email;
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
    private String nombre;
    private String apellidos;
    private Integer edad;

    @Email( message = Messages.INCORRECT_EMAIL_FORMAT)
    private String email;

    private Team equipo;

    private List<String> posicion;
}
