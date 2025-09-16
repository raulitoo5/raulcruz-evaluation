package org.example.raulcruzevaluation.team.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.raulcruzevaluation.team.application.TeamService;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamFullOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamSimpleOutputDto;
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

    // CHECKED. IT WORKS CORRECTLY
    @PostMapping
    public ResponseEntity<Boolean> save(@Valid @RequestBody CreateTeamDto createTeamDto) {
        return ResponseEntity.ok(teamService.save(createTeamDto));
    }

    // CHECKED. IT WORKS CORRECTLY
    @GetMapping(Constans.GET_TEAM_BY_ID)
    public ResponseEntity<TeamFullOutputDto> findTeamById(@PathVariable int id) {
        return ResponseEntity.ok(teamService.findTeamById(id));
    }

    // CHECKED. IT WORKS CORRECTLY
    @GetMapping
    public ResponseEntity<List<TeamSimpleOutputDto>> findAll() {
        return ResponseEntity.ok(teamService.findAllTeams());
    }

    // CHECKED. IT WORKS CORRECTLY
    @PatchMapping(Constans.UPDATE_TEAM_URL)
    public ResponseEntity<TeamSimpleOutputDto> updateTeam(@Valid @RequestBody UpdateTeamDto updateTeamDto, @PathVariable Integer id) {
        return ResponseEntity.ok(teamService.updateTeam(updateTeamDto, id));
    }

    // CHECKED. IT WORKS CORRECTLY
    @DeleteMapping(Constans.DELETE_TEAM_BY_ID)
    public ResponseEntity<Boolean> deleteTeamById(@PathVariable int id) {
        return ResponseEntity.ok(teamService.deleteTeamById(id));
    }
}

