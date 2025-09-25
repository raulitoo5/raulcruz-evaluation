package org.example.raulcruzevaluation.league.infraestructure.controller.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeagueSimpleOutputDto {
    private String league_name;
    private String description;
    private boolean active;
}
