package org.example.raulcruzevaluation.utils.mapper;

import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.jpa.PlayerJpa;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.jpa.TeamJpa;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GlobalMapper {

    // TEAM MAPPER
    TeamJpa createTeamDtoToTeam(CreateTeamDto createTeamDto);
    TeamJpa updateTeamDtoToTeam(UpdateTeamDto updateTeamDto);
    TeamJpa teamOutputDtoToTeam(TeamOutputDto teamOutputDto);

    CreateTeamDto teamToCreateTeamDto(TeamJpa team);
    UpdateTeamDto teamToUpdateTeamDto(TeamJpa team);
    TeamOutputDto teamToTeamOutputDto(TeamJpa team);


    // PLAYER MAPPER
    PlayerJpa createPlayerDtoToPlayer(CreatePlayerDto createPlayerDto);
    PlayerJpa updatePlayerDtoToPlayer(UpdatePlayerDto updateTeamDto);
    PlayerJpa playerOutputDtoToPlayer(PlayerOutputDto playerOutputDto);

    CreatePlayerDto playerToCreatePlayerDto(PlayerJpa player);
    UpdatePlayerDto playerToUpdatePlayerDto(PlayerJpa player);
    PlayerOutputDto playerToPlayerOutputDto(PlayerJpa player);

}
