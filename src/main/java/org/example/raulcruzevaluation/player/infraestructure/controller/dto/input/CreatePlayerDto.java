package org.example.raulcruzevaluation.player.infraestructure.controller.dto.input;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import org.example.raulcruzevaluation.team.infraestructure.jpa.TeamJpa;
import org.example.raulcruzevaluation.utils.Messages;

import java.util.List;

public class CreatePlayerDto {

    @NotNull(message = Messages.NOMBRE_NOT_NULL)
    private String nombre;
    private String apellidos;
    private int edad;
    private String email;

    @ManyToOne()
    @JoinColumn(name = "id_equipo")
    private TeamJpa equipo;
    private List<String> posicion;
}
