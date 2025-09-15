package org.example.raulcruzevaluation.player.application;

import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerOutputDto;

import java.util.List;

public interface PlayerService {
    boolean save(CreatePlayerDto createPlayerDto);
    PlayerOutputDto findPlayerById(int id);
    List<PlayerOutputDto> findAllPlayers();
    PlayerOutputDto updatePlayer(UpdatePlayerDto updatePlayerDto, int id);
    boolean deletePlayerById(int id);
}
