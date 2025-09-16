package org.example.raulcruzevaluation.league.domain;

import jakarta.persistence.*;
import lombok.Data;
import org.example.raulcruzevaluation.team.domain.Team;

import java.util.List;

@Data
@Table(name = "liga")
@Entity
public class League {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_liga;

    private String nombre_liga;
    private String descripcion;
    private boolean activo;

    @OneToMany(mappedBy = "liga")
    List<Team> equipos;
}
