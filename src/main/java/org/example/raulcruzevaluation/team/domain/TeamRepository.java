package org.example.raulcruzevaluation.team.domain;


import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamOutputDto;

import java.util.List;

public interface TeamRepository {
    boolean save(CreateTeamDto createTeamDto);
    TeamOutputDto findTeamById(int id);
    List<TeamOutputDto> findAllTeams();
    TeamOutputDto updateTeam(UpdateTeamDto updateTeamDto);
    boolean deleteTeamById(int id);
}

