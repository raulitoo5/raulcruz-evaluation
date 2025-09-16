package org.example.raulcruzevaluation.league.infraestructure.repository;

import org.example.raulcruzevaluation.league.domain.League;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeagueRepositoryJpa extends JpaRepository<League, Integer> {
}
