package org.example.raulcruzevaluation.team.infraestructure.jpa;

import jakarta.persistence.*;
import lombok.Data;
import org.example.raulcruzevaluation.player.domain.Player;
import org.example.raulcruzevaluation.player.infraestructure.jpa.PlayerJpa;

import java.util.List;

@Entity
@Data
public class TeamJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre_equipo;

    @OneToMany(mappedBy = "equipo")
    private List<PlayerJpa> jugadores;
}
