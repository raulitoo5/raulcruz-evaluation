package org.example.raulcruzevaluation.player.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.raulcruzevaluation.player.application.PlayerService;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.CreatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.input.UpdatePlayerDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerFullOutputDto;
import org.example.raulcruzevaluation.player.infraestructure.controller.dto.output.PlayerSimpleOutputDto;
import org.example.raulcruzevaluation.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.BASE_PLAYER_URL)
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    // CHECKED. IT WORKS CORRECTLY
    @PostMapping
    public ResponseEntity<Boolean> save(@Valid @RequestBody CreatePlayerDto createPlayerDto) {
        return ResponseEntity.ok(playerService.save(createPlayerDto));
    }

    // CHECKED. IT WORKS CORRECTLY
    @GetMapping(Constans.GET_PLAYER_BY_ID)
    public ResponseEntity<PlayerFullOutputDto> findPlayerById(@PathVariable int id) {
        return ResponseEntity.ok(playerService.findPlayerById(id));
    }

    // CHECKED. IT WORKS CORRECTLY
    @GetMapping
    public ResponseEntity<List<PlayerSimpleOutputDto>> findAll() {
        return ResponseEntity.ok(playerService.findAllPlayers());
    }

    // CHECKED. IT WORKS CORRECTLY
    @PatchMapping(Constans.UPDATE_PLAYER_URL)
    public ResponseEntity<PlayerFullOutputDto> updatePlayer(@Valid @RequestBody UpdatePlayerDto updatePlayerDto, @PathVariable int id) {
        return ResponseEntity.ok(playerService.updatePlayer(updatePlayerDto, id));
    }

    // CHECKED. IT WORKS CORRECTLY
    @DeleteMapping(Constans.DELETE_PLAYER_BY_ID)
    public ResponseEntity<Boolean> deletePlayerById(@PathVariable int id) {
        return ResponseEntity.ok(playerService.deletePlayerById(id));
    }

}
