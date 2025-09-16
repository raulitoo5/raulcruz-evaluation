package org.example.raulcruzevaluation.team.application;

import org.example.raulcruzevaluation.exception.exceptions.EntityNotFoundException;
import org.example.raulcruzevaluation.player.domain.Player;
import org.example.raulcruzevaluation.team.domain.Team;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamFullOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamSimpleOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.repository.TeamRepositoryJpa;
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
        Team team = globalMapper.createTeamDtoToTeam(createTeamDto);
        teamRepositoryJpa.save(team);
        return true;
    }

    @Override
    public TeamFullOutputDto findTeamById(int id) {
        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);

        Team team = teamRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.TEAM_NOT_FOUND));

        return globalMapper.teamToTeamFullOutputDto(team);
    }

    @Override
    public List<TeamSimpleOutputDto> findAllTeams() {
        List<Team> teams = teamRepositoryJpa.findAll();

        if(teams.isEmpty()){
            throw new EntityNotFoundException(Messages.NO_TEAM_FOUND);
        }

        return teams.stream()
                .map(team -> globalMapper.teamToTeamSimpleOutputDto(team))
                .toList();
    }

    @Override
    public TeamSimpleOutputDto updateTeam(UpdateTeamDto updateTeamDto, int id) {

        Team team = teamRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.TEAM_NOT_FOUND));

        team.setNombre_equipo(
                updateTeamDto.getNombre_equipo() != null
                        ? updateTeamDto.getNombre_equipo()
                        : team.getNombre_equipo()
        );

        team.setJugadores(
                updateTeamDto.getJugadores() != null
                        ? updateTeamDto.getJugadores().stream()
                        .map(player -> globalMapper.createPlayerDtoToPlayer(player))
                        .toList()
                        : team.getJugadores()
        );

        team.setLiga(
                updateTeamDto.getLiga() != null
                    ? updateTeamDto.getLiga()
                    : team.getLiga()
        );

        teamRepositoryJpa.save(team);
        return globalMapper.teamToTeamSimpleOutputDto(team);
    }

    @Override
    public boolean deleteTeamById(int id) {
        if(!teamRepositoryJpa.existsById(id)){
            throw new EntityNotFoundException(Messages.TEAM_NOT_FOUND);
        }

        Team team = teamRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.TEAM_NOT_FOUND));

        List<Player> jugadores = team.getJugadores();
        jugadores.forEach(player -> player.setEquipo(null));
        team.setJugadores(null);

        teamRepositoryJpa.deleteById(id);
        return true;
    }
}
