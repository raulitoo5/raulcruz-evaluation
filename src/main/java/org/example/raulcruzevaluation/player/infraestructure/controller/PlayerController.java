package org.example.raulcruzevaluation.player.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.raulcruzevaluation.player.application.PlayerService;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerFullOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerSimpleOutputDto;
import org.example.raulcruzevaluation.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.BASE_PLAYER_URL)
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @PostMapping
    public ResponseEntity<PlayerSimpleOutputDto> save(@Valid @RequestBody CreatePlayerDto createPlayerDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(playerService.save(createPlayerDto));
    }

    @GetMapping(Constans.GET_PLAYER_BY_ID)
    public ResponseEntity<PlayerFullOutputDto> findPlayerById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(playerService.findPlayerById(id));
    }

    @GetMapping
    public ResponseEntity<List<PlayerSimpleOutputDto>> findAll() {
        return ResponseEntity.status(HttpStatus.OK).body(playerService.findAllPlayers());
    }

    @PatchMapping(Constans.UPDATE_PLAYER_URL)
    public ResponseEntity<PlayerFullOutputDto> updatePlayer(@Valid @RequestBody UpdatePlayerDto updatePlayerDto, @PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(playerService.updatePlayer(updatePlayerDto, id));
    }

    @DeleteMapping(Constans.DELETE_PLAYER_BY_ID)
    public ResponseEntity<Boolean> deletePlayerById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(playerService.deletePlayerById(id));
    }
}
