package org.example.raulcruzevaluation.team.infraestructure.controller.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerOutputDto;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamOutputDto {
    private String nombre_equipo;

    private List<PlayerOutputDto> jugadores;
}
