package org.example.raulcruzevaluation.player.domain;

import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerOutputDto;

import java.util.List;

public interface PlayerRepository {
    boolean save(CreatePlayerDto createPlayerDto);
    PlayerOutputDto findPlayerById(int id);
    List<PlayerOutputDto> findAllPlayers();
    PlayerOutputDto updatePlayer(UpdatePlayerDto updatePlayerDto);
    boolean deletePlayerById(int id);
}
