package org.example.raulcruzevaluation.league.application;

import org.example.raulcruzevaluation.exception.exceptions.EntityNotFoundException;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.CreateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.UpdateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueFullOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueSimpleOutputDto;
import java.util.List;

public interface LeagueService {
    LeagueSimpleOutputDto save(CreateLeagueDto createLeagueDto);
    LeagueFullOutputDto findLeagueById(Long id) throws EntityNotFoundException;
    List<LeagueSimpleOutputDto> findAllLeagues() throws EntityNotFoundException;
    LeagueFullOutputDto updateLeague(UpdateLeagueDto updateLeagueDto, Long id) throws EntityNotFoundException;
    boolean deleteLeagueById(Long id) throws EntityNotFoundException;
}
