package org.example.raulcruzevaluation.player.application;

import jakarta.persistence.EntityNotFoundException;
import org.example.raulcruzevaluation.player.domain.PlayerRepository;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.jpa.PlayerJpa;
import org.example.raulcruzevaluation.player.infraestructure.jpa.PlayerRepositoryJpa;
import org.example.raulcruzevaluation.utils.Messages;
import org.example.raulcruzevaluation.utils.mapper.GlobalMapper;
import org.example.raulcruzevaluation.utils.validator.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerServiceImpl implements PlayerService{

    @Autowired
    private PlayerRepositoryJpa playerRepositoryJpa;

    @Autowired
    private GlobalMapper globalMapper;

    @Override
    public boolean save(CreatePlayerDto createPlayerDto) {
        PlayerJpa player = globalMapper.createPlayerDtoToPlayer(createPlayerDto);
        playerRepositoryJpa.save(player);
        return true;
    }

    @Override
    public PlayerOutputDto findPlayerById(int id) {
        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);

        PlayerJpa player = playerRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.PLAYER_NOT_FOUND));

        return globalMapper.playerToPlayerOutputDto(player);
    }

    @Override
    public List<PlayerOutputDto> findAllPlayers() {
        List<PlayerJpa> players = playerRepositoryJpa.findAll();

        if(players.isEmpty()){
            throw new EntityNotFoundException((Messages.NO_PLAYER_FOUND));
        }

        return players.stream()
                .map(player -> globalMapper.playerToPlayerOutputDto(player))
                .toList();
    }

    @Override
    public PlayerOutputDto updatePlayer(UpdatePlayerDto updatePlayerDto, int id) {

        if(!playerRepositoryJpa.existsById(id)){
            throw new EntityNotFoundException(Messages.PLAYER_NOT_FOUND);
        }

        PlayerJpa player = globalMapper.updatePlayerDtoToPlayer(updatePlayerDto);
        playerRepositoryJpa.save(player);
        return globalMapper.playerToPlayerOutputDto(player);
    }

    @Override
    public boolean deletePlayerById(int id) {
        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);

        if(!playerRepositoryJpa.existsById(id)){
            throw new EntityNotFoundException(Messages.PLAYER_NOT_FOUND);
        }

        playerRepositoryJpa.deleteById(id);
        return true;
    }
}
