package org.example.raulcruzevaluation.player.infraestructure.repository;

import org.example.raulcruzevaluation.player.domain.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepositoryJpa extends JpaRepository <Player, Integer> {
}
