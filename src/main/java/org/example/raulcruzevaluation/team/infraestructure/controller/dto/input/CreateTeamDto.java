package org.example.raulcruzevaluation.team.infraestructure.controller.dto.input;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.league.domain.League;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.utils.Messages;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateTeamDto {

    @NotNull(message = Messages.NOMBRE_NOT_NULL)
    private String nombre_equipo;

    private List<CreatePlayerDto> jugadores;
    private League liga;
}
