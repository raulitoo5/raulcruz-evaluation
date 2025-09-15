package org.example.raulcruzevaluation.player.infraestructure.jpa;

import jakarta.persistence.*;
import lombok.Data;
import org.example.raulcruzevaluation.team.infraestructure.jpa.TeamJpa;

import java.util.List;

@Entity
@Data
public class PlayerJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String apellidos;
    private int edad;
    private String email;

    @ManyToOne()
    @JoinColumn(name = "id_equipo")
    private TeamJpa equipo;
    private List<String> posicion;
}
