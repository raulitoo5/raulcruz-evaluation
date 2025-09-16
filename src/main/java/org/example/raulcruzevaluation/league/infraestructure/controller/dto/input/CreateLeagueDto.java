package org.example.raulcruzevaluation.league.infraestructure.controller.dto.input;

import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.team.domain.Team;
import org.example.raulcruzevaluation.utils.Messages;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateLeagueDto {
    @NotNull(message = Messages.NOMBRE_NOT_NULL)
    private String nombre_liga;
    private String descripcion;

    @NotNull(message = Messages.ACTIVE_NOT_NULL)
    private boolean activo = false;

    List<Team> equipos;
}
