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
@Table(name = "teams")
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = Messages.NOMBRE_NOT_NULL)
    private String team_name;

    @OneToMany(mappedBy = "team")
    private List<Player> players;

    @ManyToOne
    @JoinColumn(name = "id_liga")
    private League league;
}