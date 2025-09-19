package org.example.raulcruzevaluation.player.application;

import org.example.raulcruzevaluation.exception.exceptions.EntityNotFoundException;
import org.example.raulcruzevaluation.player.domain.Player;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerFullOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerSimpleOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.repository.PlayerRepositoryJpa;
import org.example.raulcruzevaluation.team.domain.Team;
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
    public boolean save(CreatePlayerDto createPlayerDto) {
        Player player = globalMapper.createPlayerDtoToPlayer(createPlayerDto);
        playerRepositoryJpa.save(player);
        return true;
    }

    @Override
    public PlayerFullOutputDto findPlayerById(int id) {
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
    public PlayerFullOutputDto updatePlayer(UpdatePlayerDto updatePlayerDto, int id) {

        Player playerJpa = playerRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.PLAYER_NOT_FOUND));

        // PONERLO AQUÍ EN MAPPER
        if ((updatePlayerDto.getNombre() != null))
            playerJpa.setNombre(updatePlayerDto.getNombre());

        if(updatePlayerDto.getApellidos() != null)
            playerJpa.setApellidos(updatePlayerDto.getApellidos());

        if(updatePlayerDto.getEdad() != null)
            playerJpa.setEdad(updatePlayerDto.getEdad());

        if(updatePlayerDto.getEmail() != null)
            playerJpa.setEmail(updatePlayerDto.getEmail());

        // I consider that a player can exist although it doesn’t belong to a team, so
        // I put this if-else because I want to handle the case in which the team of a player can be null
        if(updatePlayerDto.getEquipo()!= null){

            Team team = teamRepositoryJpa.findById(updatePlayerDto.getEquipo().getId())
                    .orElseThrow(() -> new EntityNotFoundException(Messages.TEAM_NOT_FOUND));

            playerJpa.setEquipo(team);
        }else{
            playerJpa.setEquipo(null);
        }

        if(updatePlayerDto.getPosicion() != null)
            playerJpa.setPosicion(updatePlayerDto.getPosicion());

        playerRepositoryJpa.save(playerJpa);
        return globalMapper.playerToPlayerFullOutputDto(playerJpa);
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
