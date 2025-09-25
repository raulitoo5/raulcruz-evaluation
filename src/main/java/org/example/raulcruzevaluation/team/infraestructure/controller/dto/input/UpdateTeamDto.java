package org.example.raulcruzevaluation.team.infraestructure.controller.dto.input;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateTeamDto {
    private String team_name;
    private Long leagueId;
}
