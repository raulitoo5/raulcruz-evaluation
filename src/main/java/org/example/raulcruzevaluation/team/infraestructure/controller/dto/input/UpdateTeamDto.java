package org.example.raulcruzevaluation.team.infraestructure.controller.dto.input;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.utils.Messages;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTeamDto {
    @NotNull(message = Messages.ID_NOT_NULL)
    private int id;
    private String nombre_equipo;

    private List<CreatePlayerDto> jugadores;
}
