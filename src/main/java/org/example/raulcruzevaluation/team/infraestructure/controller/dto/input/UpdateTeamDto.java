package org.example.raulcruzevaluation.team.infraestructure.controller.dto.input;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.league.domain.League;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTeamDto {
    private String nombre_equipo;

    private List<CreatePlayerDto> jugadores;
    private League liga;
}
