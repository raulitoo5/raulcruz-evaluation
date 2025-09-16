package org.example.raulcruzevaluation.league.application;

import org.example.raulcruzevaluation.exception.exceptions.EntityNotFoundException;
import org.example.raulcruzevaluation.league.domain.League;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.CreateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.UpdateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueFullOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueSimpleOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.repository.LeagueRepositoryJpa;
import org.example.raulcruzevaluation.team.domain.Team;
import org.example.raulcruzevaluation.team.infraestructure.repository.TeamRepositoryJpa;
import org.example.raulcruzevaluation.utils.Messages;
import org.example.raulcruzevaluation.utils.mapper.GlobalMapper;
import org.example.raulcruzevaluation.utils.validator.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeagueServiceImpl implements LeagueService {

    @Autowired
    private LeagueRepositoryJpa leagueRepositoryJpa;
    @Autowired
    private TeamRepositoryJpa teamRepositoryJpa;
    @Autowired
    GlobalMapper mapper;

    @Override
    public boolean save(CreateLeagueDto createLeagueDto) {
        League league = mapper.createLeagueDtoToLeague(createLeagueDto);
        leagueRepositoryJpa.save(league);
        return true;
    }

    @Override
    public LeagueFullOutputDto findLeagueById(Integer id) {

        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);

        League league = leagueRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.LEAGUE_NOT_FOUND));

        return mapper.leagueToLeagueFullOutputDto(league);

    }

    @Override
    public List<LeagueSimpleOutputDto> findAllLeagues() {
        List<League> leagues = leagueRepositoryJpa.findAll();

        if(leagues.isEmpty())
            throw new EntityNotFoundException(Messages.NO_LEAGUE_FOUND);

        return leagues.stream()
                .map(league -> mapper.leagueToLeagueSimpleOutputDto(league))
                .toList();
    }

    @Override
    public LeagueFullOutputDto updateLeague(UpdateLeagueDto updateLeagueDto, Integer id) {
        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);

        League league = leagueRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.LEAGUE_NOT_FOUND));

        if ((updateLeagueDto.getNombre_liga() != null))
            league.setNombre_liga(updateLeagueDto.getNombre_liga());

        if(updateLeagueDto.getDescripcion() != null)
            league.setDescripcion(updateLeagueDto.getDescripcion());

        if(updateLeagueDto.isActivo() != league.isActivo())
            league.setActivo(updateLeagueDto.isActivo());

        leagueRepositoryJpa.save(league);
        return mapper.leagueToLeagueFullOutputDto(league);
    }

    @Override
    public boolean deleteLeagueById(Integer id) {
        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);

        League league = leagueRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.LEAGUE_NOT_FOUND));

        for (Team team : league.getEquipos()) {
            team.setLiga(null);
            teamRepositoryJpa.save(team);
        }

        leagueRepositoryJpa.deleteById(id);
        return true;
    }
}
