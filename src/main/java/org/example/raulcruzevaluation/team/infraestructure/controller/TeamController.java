package org.example.raulcruzevaluation.team.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.raulcruzevaluation.team.application.TeamService;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.CreateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.input.UpdateTeamDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamFullOutputDto;
import org.example.raulcruzevaluation.team.infraestructure.controller.dto.output.TeamSimpleOutputDto;
import org.example.raulcruzevaluation.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.BASE_TEAM_URL)
public class TeamController {

    @Autowired
    private TeamService teamService;

    @PostMapping
    public ResponseEntity<TeamSimpleOutputDto> save(@Valid @RequestBody CreateTeamDto createTeamDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teamService.save(createTeamDto));
    }

    @GetMapping(Constans.GET_TEAM_BY_ID)
    public ResponseEntity<TeamFullOutputDto> findTeamById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(teamService.findTeamById(id));
    }

    @GetMapping
    public ResponseEntity<List<TeamSimpleOutputDto>> findAll() {
        return ResponseEntity.status(HttpStatus.OK).body(teamService.findAllTeams());
    }

    @PatchMapping(Constans.UPDATE_TEAM_URL)
    public ResponseEntity<TeamSimpleOutputDto> updateTeam(@Valid @RequestBody UpdateTeamDto updateTeamDto, @PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(teamService.updateTeam(updateTeamDto, id));
    }

    @DeleteMapping(Constans.DELETE_TEAM_BY_ID)
    public ResponseEntity<Boolean> deleteTeamById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(teamService.deleteTeamById(id));
    }
}

