package org.example.raulcruzevaluation.team.infraestructure.controller.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueSimpleOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerSimpleOutputDto;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamFullOutputDto{
    private String nombre_equipo;
    private List<PlayerSimpleOutputDto> jugadores;
    private LeagueSimpleOutputDto liga;
}
