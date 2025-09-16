package org.example.raulcruzevaluation.league.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.raulcruzevaluation.league.application.LeagueService;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.CreateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.UpdateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueFullOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueSimpleOutputDto;
import org.example.raulcruzevaluation.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.BASE_LEAGUE_URL)
public class LeagueController {

    @Autowired
    private LeagueService leagueService;

    @PostMapping
    public ResponseEntity<Boolean> save(@Valid @RequestBody CreateLeagueDto createLeagueDto) {
        return ResponseEntity.ok(leagueService.save(createLeagueDto));
    }

    @GetMapping(Constans.GET_LEAGUE_BY_ID)
    public ResponseEntity<LeagueFullOutputDto> dd(@PathVariable Integer id) {
        return ResponseEntity.ok(leagueService.findLeagueById(id));
    }

    @GetMapping
    public ResponseEntity<List<LeagueSimpleOutputDto>> findAll() {
        return ResponseEntity.ok(leagueService.findAllLeagues());
    }

    @PatchMapping(Constans.UPDATE_LEAGUE_URL)
    public ResponseEntity<LeagueSimpleOutputDto> dd(@Valid @RequestBody UpdateLeagueDto updateLeagueDto, @PathVariable Integer id) {
        return ResponseEntity.ok(leagueService.updateLeague(updateLeagueDto, id));
    }

    @DeleteMapping(Constans.DELETE_LEAGUE_BY_ID)
    public ResponseEntity<Boolean> deletePlayerById(@PathVariable Integer id) {
        return ResponseEntity.ok(leagueService.deleteLeagueById(id));
    }
}
