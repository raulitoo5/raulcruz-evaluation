package org.example.raulcruzevaluation.league.application;

import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.CreateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.UpdateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueFullOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueSimpleOutputDto;
import java.util.List;

public interface LeagueService {
    boolean save(CreateLeagueDto createLeagueDto);
    LeagueFullOutputDto findLeagueById(Integer id);
    List<LeagueSimpleOutputDto> findAllLeagues();
    LeagueSimpleOutputDto updateLeague(UpdateLeagueDto updateLeagueDto, Integer id);
    boolean deleteLeagueById(Integer id);
}
