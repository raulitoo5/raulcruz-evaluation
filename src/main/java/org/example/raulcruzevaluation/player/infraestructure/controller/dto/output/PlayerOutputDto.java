package org.example.raulcruzevaluation.player.infraestructure.controller.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.team.infraestructure.jpa.TeamJpa;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerOutputDto {
    private String nombre;
    private String apellidos;
    private int edad;
    private String email;

    private TeamJpa equipo;

    private List<String> posicion;
}
