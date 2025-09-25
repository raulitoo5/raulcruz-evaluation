package org.example.raulcruzevaluation.player.application;

import jakarta.transaction.Transactional;
import org.example.raulcruzevaluation.exception.exceptions.EntityNotFoundException;
import org.example.raulcruzevaluation.player.domain.Player;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerFullOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerSimpleOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.repository.PlayerRepositoryJpa;
import org.example.raulcruzevaluation.team.domain.Team;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamSimpleOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.repository.TeamRepositoryJpa;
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
    private TeamRepositoryJpa teamRepositoryJpa;

    @Autowired
    private GlobalMapper globalMapper;

    @Override
    public PlayerSimpleOutputDto save(CreatePlayerDto createPlayerDto) {
        Player player = globalMapper.createPlayerDtoToPlayer(createPlayerDto);

        if(createPlayerDto.getTeam() != null){
            Team team = teamRepositoryJpa.findById(createPlayerDto.getTeam().getId())
                    .orElseThrow(() -> new EntityNotFoundException(Messages.TEAM_NOT_FOUND));
            player.setTeam(team);
        }

        playerRepositoryJpa.save(player);
        return globalMapper.playerToPlayerSimpleOutputDto(player);
    }

    @Override
    public PlayerFullOutputDto findPlayerById(Long id) {
        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);


        Player player = playerRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.PLAYER_NOT_FOUND));

        return globalMapper.playerToPlayerFullOutputDto(player);
    }

    @Override
    public List<PlayerSimpleOutputDto> findAllPlayers() {
        List<Player> players = playerRepositoryJpa.findAll();

        if(players.isEmpty()){
            throw new EntityNotFoundException((Messages.NO_PLAYER_FOUND));
        }

        return players.stream()
                .map(player -> globalMapper.playerToPlayerSimpleOutputDto(player))
                .toList();
    }

    @Override
    @Transactional
    public PlayerFullOutputDto updatePlayer(UpdatePlayerDto updatePlayerDto, Long id) {

        Player playerJpa = playerRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.PLAYER_NOT_FOUND));

        globalMapper.updaterPlayer(updatePlayerDto, playerJpa);

        return globalMapper.playerToPlayerFullOutputDto(playerJpa);
    }

    @Override
    public boolean deletePlayerById(Long id) {
        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);

        if(!playerRepositoryJpa.existsById(id)){
            throw new EntityNotFoundException(Messages.PLAYER_NOT_FOUND);
        }

        playerRepositoryJpa.deleteById(id);
        return true;
    }
}
