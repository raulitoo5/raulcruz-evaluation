package org.example.raulcruzevaluation.utils.mapper;

import org.example.raulcruzevaluation.exception.exceptions.EntityNotFoundException;
import org.example.raulcruzevaluation.league.domain.League;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.CreateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.UpdateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueFullOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueSimpleOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.repository.LeagueRepositoryJpa;
import org.example.raulcruzevaluation.player.domain.Player;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerFullOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerSimpleOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.repository.PlayerRepositoryJpa;
import org.example.raulcruzevaluation.team.domain.Team;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamFullOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamSimpleOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.repository.TeamRepositoryJpa;
import org.example.raulcruzevaluation.utils.Messages;
import org.hibernate.sql.Update;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class GlobalMapper {

    @Autowired
    protected TeamRepositoryJpa teamRepositoryJpa;
    @Autowired
    protected PlayerRepositoryJpa playerRepositoryJpa;
    @Autowired
    protected LeagueRepositoryJpa leagueRepositoryJpa;

    // TEAM MAPPER
    public abstract Team createTeamDtoToTeam(CreateTeamDto createTeamDto);

    public abstract TeamSimpleOutputDto teamToTeamSimpleOutputDto(Team team);
    public abstract TeamFullOutputDto teamToTeamFullOutputDto(Team team);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    public abstract void updateTeam(UpdateTeamDto updateTeamDto, @MappingTarget Team team);

    public void updaterTeam(UpdateTeamDto updateTeamDto, @MappingTarget Team team) {
        updateTeam(updateTeamDto, team);
        if(updateTeamDto.getLeagueId() != null) {
            League liga = leagueRepositoryJpa.findById(updateTeamDto.getLeagueId())
                    .orElseThrow(() -> new EntityNotFoundException(Messages.LEAGUE_NOT_FOUND));
            team.setLeague(liga);
        }
    }

    // PLAYER MAPPER
    public abstract Player createPlayerDtoToPlayer(CreatePlayerDto createPlayerDto);

    public abstract PlayerSimpleOutputDto playerToPlayerSimpleOutputDto(Player player);
    public abstract PlayerFullOutputDto playerToPlayerFullOutputDto(Player player);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    public abstract void updatePlayer(UpdatePlayerDto updatePlayerDto, @MappingTarget Player player);

    public void updaterPlayer(UpdatePlayerDto updatePlayerDto, @MappingTarget Player player) {
        updatePlayer(updatePlayerDto, player);
        if(updatePlayerDto.getTeam() != null){
            Team team = teamRepositoryJpa.findById(updatePlayerDto.getTeam().getId())
                    .orElseThrow(() -> new EntityNotFoundException(Messages.TEAM_NOT_FOUND));
            player.setTeam(team);
        }
    }

    // LEAGUE MAPPER
    public abstract League createLeagueDtoToLeague(CreateLeagueDto createLeagueDto);

    public abstract LeagueSimpleOutputDto leagueToLeagueSimpleOutputDto(League league);
    public abstract LeagueFullOutputDto leagueToLeagueFullOutputDto(League league);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    public abstract void updateLeague(UpdateLeagueDto updateLeagueDto, @MappingTarget League league);

}
