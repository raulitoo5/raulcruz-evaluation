package org.example.raulcruzevaluation.team.application;

import org.example.raulcruzevaluation.Exception.Exceptions.NotFoundException;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.jpa.TeamJpa;
import org.example.raulcruzevaluation.team.infraestructure.jpa.TeamRepositoryJpa;
import org.example.raulcruzevaluation.utils.Messages;
import org.example.raulcruzevaluation.utils.mapper.GlobalMapper;
import org.example.raulcruzevaluation.utils.validator.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamServiceImpl implements TeamService{

    @Autowired
    private TeamRepositoryJpa teamRepositoryJpa;

    @Autowired
    private GlobalMapper globalMapper;

    @Override
    public boolean save(CreateTeamDto createTeamDto) {
        TeamJpa team = globalMapper.createTeamDtoToTeam(createTeamDto);
        teamRepositoryJpa.save(team);
        return true;
    }

    @Override
    public TeamOutputDto findTeamById(int id) {
        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);

        TeamJpa team = teamRepositoryJpa.findById(id)
                .orElseThrow(() -> new NotFoundException(Messages.TEAM_NOT_FOUND));

        return globalMapper.teamToTeamOutputDto(team);
    }

    @Override
    public List<TeamOutputDto> findAllTeams() {
        List<TeamJpa> teams = teamRepositoryJpa.findAll();

        if(teams.isEmpty()){
            throw new NotFoundException(Messages.NO_TEAM_FOUND);
        }

        return teams.stream()
                .map(team -> globalMapper.teamToTeamOutputDto(team))
                .toList();
    }

    @Override
    public TeamOutputDto updateTeam(UpdateTeamDto updateTeamDto, int id) {

        if(!teamRepositoryJpa.existsById(id)){
            throw new NotFoundException(Messages.TEAM_NOT_FOUND);
        }

        TeamJpa team = globalMapper.updateTeamDtoToTeam(updateTeamDto);
        teamRepositoryJpa.save(team);
        return globalMapper.teamToTeamOutputDto(team);
    }

    @Override
    public boolean deleteTeamById(int id) {
        if(!teamRepositoryJpa.existsById(id)){
            throw new NotFoundException(Messages.TEAM_NOT_FOUND);
        }

        teamRepositoryJpa.deleteById(id);
        return true;
    }
}
