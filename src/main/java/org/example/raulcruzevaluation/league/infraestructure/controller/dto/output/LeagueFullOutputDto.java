package org.example.raulcruzevaluation.league.infraestructure.controller.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamSimpleOutputDto;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeagueFullOutputDto {
    private String nombre_liga;
    private String descripcion;
    private boolean activo;
    List<TeamSimpleOutputDto> equipos;
}
