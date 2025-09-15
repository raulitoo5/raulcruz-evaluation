package org.example.raulcruzevaluation.player.domain;

import java.util.List;

public interface PlayerRepository {
    boolean save(CreatePlayerDto createPlayerDto);
    PlayerOutputDto findPlayerById(int id);
    List<PlayerOutputDto> findAllPlayers();
    PlayerOutputDto updatePlayer(UpdatePlayerDto updatePlayerDto);
    boolean deletePlayerById(int id);
}
