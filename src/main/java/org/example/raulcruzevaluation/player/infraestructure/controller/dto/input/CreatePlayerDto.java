package org.example.raulcruzevaluation.player.infraestructure.controller.dto.input;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.team.infraestructure.jpa.TeamJpa;
import org.example.raulcruzevaluation.utils.Messages;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePlayerDto {

    @NotNull(message = Messages.NOMBRE_NOT_NULL)
    private String nombre;
    @NotNull(message = Messages.APELLIDOS_NOT_NULL)
    private String apellidos;
    @NotNull(message = Messages.EDAD_NOT_NULL)
    private int edad;

    @Email( message = Messages.INCORRECT_EMAIL_FORMAT)
    @NotNull(message = Messages.EMAIL_NOT_NULL)
    private String email;

    private TeamJpa equipo;

    private List<String> posicion;
}
