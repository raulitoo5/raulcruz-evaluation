package org.example.raulcruzevaluation.player.application;

import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerFullOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerSimpleOutputDto;

import java.util.List;

public interface PlayerService {
    PlayerSimpleOutputDto save(CreatePlayerDto createPlayerDto);
    PlayerFullOutputDto findPlayerById(Long id);
    List<PlayerSimpleOutputDto> findAllPlayers();
    PlayerFullOutputDto updatePlayer(UpdatePlayerDto updatePlayerDto, Long id);
    boolean deletePlayerById(Long id);
}
