package org.example.raulcruzevaluation.league.infraestructure.controller.dto.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.utils.Messages;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateLeagueDto {
    @NotBlank(message = Messages.NOMBRE_NOT_NULL)
    private String league_name;
    private String description;

    @NotNull(message = Messages.ACTIVE_NOT_NULL)
    private boolean active = true;
}
