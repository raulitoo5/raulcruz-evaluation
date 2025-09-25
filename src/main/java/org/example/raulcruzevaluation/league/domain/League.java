package org.example.raulcruzevaluation.league.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.example.raulcruzevaluation.team.domain.Team;

import java.util.List;

@Data
@Table(name = "league")
@Entity
public class League {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String league_name;
    private String description;
    private boolean active;

    @OneToMany(mappedBy = "league")
    List<Team> teams;
}
