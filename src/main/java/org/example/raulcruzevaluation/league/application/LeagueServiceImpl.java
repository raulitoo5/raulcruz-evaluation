package org.example.raulcruzevaluation.league.application;

import org.example.raulcruzevaluation.exception.exceptions.EntityNotFoundException;
import org.example.raulcruzevaluation.league.domain.League;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.CreateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.input.UpdateLeagueDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueFullOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.controller.dto.output.LeagueSimpleOutputDto;
import org.example.raulcruzevaluation.league.infraestructure.repository.LeagueRepositoryJpa;
import org.example.raulcruzevaluation.utils.Messages;
import org.example.raulcruzevaluation.utils.mapper.GlobalMapper;
import org.example.raulcruzevaluation.utils.validator.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeagueServiceImpl implements LeagueService {

    @Autowired
    private LeagueRepositoryJpa leagueRepositoryJpa;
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
    public LeagueSimpleOutputDto updateLeague(UpdateLeagueDto updateLeagueDto, Integer id) {
        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);

        League league = leagueRepositoryJpa.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(Messages.LEAGUE_NOT_FOUND));

        if ((updateLeagueDto.getNombre_liga() != null))
            league.setNombre_liga(updateLeagueDto.getNombre_liga());

        if(updateLeagueDto.getDescripcion() != null)
            league.setDescripcion(updateLeagueDto.getDescripcion());

        if(updateLeagueDto.isActivo() != league.isActivo())
            league.setActivo(updateLeagueDto.isActivo());

        if(updateLeagueDto.getEquipos() != null)
            league.setEquipos(updateLeagueDto.getEquipos());

        leagueRepositoryJpa.save(league);
        return mapper.leagueToLeagueSimpleOutputDto(league);
    }

    @Override
    public boolean deleteLeagueById(Integer id) {
        Validator.validateInt(id, Messages.ASSERT_POSITIVE_ID);

        leagueRepositoryJpa.deleteById(id);
        return true;
    }
}
