package org.example.raulcruzevaluation.team.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.raulcruzevaluation.team.application.TeamService;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamOutputDto;
import org.example.raulcruzevaluation.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.BASE_TEAM_URL)
public class TeamController {

    @Autowired
    private TeamService teamService;

    @PostMapping
    public ResponseEntity<Boolean> save(@Valid @RequestBody CreateTeamDto createTeamDto) {
        return ResponseEntity.ok(teamService.save(createTeamDto));
    }

    @GetMapping(Constans.GET_TEAM_BY_ID)
    public ResponseEntity<TeamOutputDto> findTeamById(@PathVariable int id) {
        return ResponseEntity.ok(teamService.findTeamById(id));
    }

    @GetMapping
    public ResponseEntity<List<TeamOutputDto>> findAll() {
        return ResponseEntity.ok(teamService.findAllTeams());
    }


    @PutMapping(Constans.UPDATE_TEAM_URL)
    public ResponseEntity<TeamOutputDto> updateBook(@RequestBody @Valid UpdateTeamDto updateTeamDto, @PathVariable int id) {
        return ResponseEntity.ok(teamService.updateTeam(updateTeamDto, id));
    }

    @DeleteMapping(Constans.DELETE_TEAM_BY_ID)
    public ResponseEntity<Boolean> deleteTeamById(@PathVariable int id) {
        return ResponseEntity.ok(teamService.deleteTeamById(id));
    }

}

