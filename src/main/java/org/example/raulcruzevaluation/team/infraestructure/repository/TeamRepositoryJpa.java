package org.example.raulcruzevaluation.team.infraestructure.repository;

import org.example.raulcruzevaluation.team.domain.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepositoryJpa extends JpaRepository<Team, Integer> {
}
