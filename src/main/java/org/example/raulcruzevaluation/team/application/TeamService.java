package org.example.raulcruzevaluation.team.application;

import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamFullOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamSimpleOutputDto;

import java.util.List;

public interface TeamService {
    TeamSimpleOutputDto save(CreateTeamDto createTeamDto);
    TeamFullOutputDto findTeamById(Long id);
    List<TeamSimpleOutputDto> findAllTeams();
    TeamSimpleOutputDto updateTeam(UpdateTeamDto updateTeamDto, Long id);
    boolean deleteTeamById(Long id);
}
