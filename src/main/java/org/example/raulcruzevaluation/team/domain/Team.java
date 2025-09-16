package org.example.raulcruzevaluation.team.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.example.raulcruzevaluation.league.domain.League;
import org.example.raulcruzevaluation.player.domain.Player;
import org.example.raulcruzevaluation.utils.Messages;

import java.util.List;

@Entity
@Data
@Table(name = "equipos")
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = Messages.NOMBRE_NOT_NULL)
    private String nombre_equipo;

    @OneToMany(mappedBy = "equipo")
    private List<Player> jugadores;

    @ManyToOne
    @JoinColumn(name = "id_liga")
    private League liga;
}