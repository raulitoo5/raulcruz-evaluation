package org.example.raulcruzevaluation.league.infraestructure.controller.dto.input;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.team.domain.Team;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateLeagueDto {
    private String nombre_liga;
    private String descripcion;
    private boolean activo;
    List<Team> equipos;
}
