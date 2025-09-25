package org.example.raulcruzevaluation.league.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.raulcruzevaluation.league.application.LeagueService;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.CreateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.UpdateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueFullOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueSimpleOutputDto;
import org.example.raulcruzevaluation.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.BASE_LEAGUE_URL)
public class LeagueController {

    @Autowired
    private LeagueService leagueService;

    @PostMapping
    public ResponseEntity<LeagueSimpleOutputDto> save(@Valid @RequestBody CreateLeagueDto createLeagueDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(leagueService.save(createLeagueDto));
    }

    @GetMapping(Constans.GET_LEAGUE_BY_ID)
    public ResponseEntity<LeagueFullOutputDto> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(leagueService.findLeagueById(id));
    }

    @GetMapping
    public ResponseEntity<List<LeagueSimpleOutputDto>> findAll() {
        return ResponseEntity.status(HttpStatus.OK).body(leagueService.findAllLeagues());
    }

    @PatchMapping(Constans.UPDATE_LEAGUE_URL)
    public ResponseEntity<LeagueFullOutputDto> modifyLeague(@Valid @RequestBody UpdateLeagueDto updateLeagueDto, @PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(leagueService.updateLeague(updateLeagueDto, id));
    }

    @DeleteMapping(Constans.DELETE_LEAGUE_BY_ID)
    public ResponseEntity<Boolean> deletePlayerById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(leagueService.deleteLeagueById(id));
    }
}
