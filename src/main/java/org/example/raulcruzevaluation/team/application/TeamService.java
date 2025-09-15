package org.example.raulcruzevaluation.team.application;

import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamOutputDto;

import java.util.List;

public interface TeamService {
    boolean save(CreateTeamDto createTeamDto);
    TeamOutputDto findTeamById(int id);
    List<TeamOutputDto> findAllTeams();
    TeamOutputDto updateTeam(UpdateTeamDto updateTeamDto, int id);
    boolean deleteTeamById(int id);
}
