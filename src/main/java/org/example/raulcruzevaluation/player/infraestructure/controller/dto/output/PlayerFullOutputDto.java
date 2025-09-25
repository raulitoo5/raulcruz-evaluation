package org.example.raulcruzevaluation.player.infraestructure.controller.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamSimpleOutputDto;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerFullOutputDto{
    private String name;
    private String surnames;

    private Integer age;
    private String email;

    private List<String> position;
    private TeamSimpleOutputDto team;
}
