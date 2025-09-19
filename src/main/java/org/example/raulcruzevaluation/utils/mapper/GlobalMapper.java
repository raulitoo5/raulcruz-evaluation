package org.example.raulcruzevaluation.utils.mapper;

import org.example.raulcruzevaluation.league.domain.League;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.CreateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.UpdateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueFullOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueSimpleOutputDto;
import org.example.raulcruzevaluation.player.domain.Player;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerFullOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerSimpleOutputDto;
import org.example.raulcruzevaluation.team.domain.Team;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamFullOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamSimpleOutputDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GlobalMapper {

    // TEAM MAPPER
    Team createTeamDtoToTeam(CreateTeamDto createTeamDto);
    Team teamSimpleOutputDtoToTeam(TeamSimpleOutputDto teamSimpleOutputDto);

    TeamSimpleOutputDto teamToTeamSimpleOutputDto(Team team);
    TeamFullOutputDto teamToTeamFullOutputDto(Team team);

    // PLAYER MAPPER
    Player createPlayerDtoToPlayer(CreatePlayerDto createPlayerDto);
    Player playerSimpleOutputDtoToPlayer(PlayerSimpleOutputDto playerSimpleOutputDto);

    PlayerSimpleOutputDto playerToPlayerSimpleOutputDto(Player player);
    PlayerFullOutputDto playerToPlayerFullOutputDto(Player player);

    // LEAGUE MAPPER
    League createLeagueDtoToLeague(CreateLeagueDto createLeagueDto);
    League leagueSimpleOutputDtoToLeague(LeagueSimpleOutputDto leagueSimpleOutputDto);

    LeagueSimpleOutputDto leagueToLeagueSimpleOutputDto(League league);
    LeagueFullOutputDto leagueToLeagueFullOutputDto(League league);

}
