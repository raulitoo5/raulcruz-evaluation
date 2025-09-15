package org.example.raulcruzevaluation.player.infraestructure.jpa;

import org.example.raulcruzevaluation.player.domain.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepositoryJpa extends JpaRepository <PlayerJpa, Integer> {
}
