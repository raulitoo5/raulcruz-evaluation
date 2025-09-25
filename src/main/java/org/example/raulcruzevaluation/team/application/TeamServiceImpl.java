package org.example.raulcruzevaluation.team.application;

import jakarta.transaction.Transactional;
import org.example.raulcruzevaluation.exception.exceptions.EntityNotFoundException;
import org.example.raulcruzevaluation.league.domain.League;
import org.example.raulcruzevaluation.league.infraestructure.repository.LeagueRepositoryJpa;
import org.example.raulcruzevaluation.player.domain.Player;
import org.example.raulcruzevaluation.player.infraestructure.repository.PlayerRepositoryJpa;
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
    private LeagueRepositoryJpa leagueRepositoryJpa;

    @Autowired
    private PlayerRepositoryJpa playerRepositoryJpa;

    @Autowired
    private GlobalMapper globalMapper;

    @Override
    public TeamSimpleOutputDto save(CreateTeamDto createTeamDto) {
        // I used this if statement because you can create a team without an associated league,
        // but if you provide a league id, we have to ensure that this id references a valid league
        if (createTeamDto.getLeague() != null && createTeamDto.getLeague().getId() != null) {
            League liga = leagueRepositoryJpa.findById(createTeamDto.getLeague().getId())
                    .orElseThrow(() -> new EntityNotFoundException(Messages.LEAGUE_NOT_FOUND));
            createTeamDto.setLeague(liga);
        }else{
            createTeamDto.setLeague(null);
        }

        if (createTeamDto.getPlayers() != null) {
            List<Player> jugadores = createTeamDto.getPlayers();

            List<Player> jugadoresAux = List.of();
            jugadores.forEach(player -> {
                jugadoresAux.add(playerRepositoryJpa.findById(player.getId())
                        .orElseThrow(() -> new EntityNotFoundException(Messages.PLAYER_NOT_FOUND)));
            });

            createTeamDto.setPlayers(jugadoresAux);
        }else{
            createTeamDto.setPlayers(null);
        }


        Team team = globalMapper.createTeamDtoToTeam(createTeamDto);
        teamRepositoryJpa.save(team);
        return globalMapper.teamToTeamSimpleOutputDto(team);
    }

    @Override
    public TeamFullOutputDto findTeamById(Long id) {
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
    @Transactional
    public TeamSimpleOutputDto updateTeam(UpdateTeamDto updateTeamDto, Long id) {
        Team team = teamRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.TEAM_NOT_FOUND));

        globalMapper.updaterTeam(updateTeamDto, team);

        return globalMapper.teamToTeamSimpleOutputDto(team);
    }

    @Override
    public boolean deleteTeamById(Long id) {

        Team team = teamRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.TEAM_NOT_FOUND));

        List<Player> jugadores = team.getPlayers();
        jugadores.forEach(player -> player.setTeam(null));
        team.setPlayers(null);

        teamRepositoryJpa.deleteById(id);
        return true;
    }
}
