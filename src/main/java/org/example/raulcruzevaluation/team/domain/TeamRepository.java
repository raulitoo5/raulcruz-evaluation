package org.example.raulcruzevaluation.team.domain;


import java.util.List;

public interface TeamRepository {
    boolean save(CreateTeamDto createTeamDto);
    TeamOutputDto findTeamById(int id);
    List<TeamOutputDto> findAllTeams();
    TeamOutputDto updateTeam(UpdateTeamDto updateTeamDto);
    boolean deleteTeamById(int id);
}

