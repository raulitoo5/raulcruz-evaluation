package org.example.raulcruzevaluation.player.application;

import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerFullOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerSimpleOutputDto;

import java.util.List;

public interface PlayerService {
    boolean save(CreatePlayerDto createPlayerDto);
    PlayerFullOutputDto findPlayerById(int id);
    List<PlayerSimpleOutputDto> findAllPlayers();
    PlayerSimpleOutputDto updatePlayer(UpdatePlayerDto updatePlayerDto, int id);
    boolean deletePlayerById(int id);
}
