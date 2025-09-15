package org.example.raulcruzevaluation.player.domain;

import org.example.raulcruzevaluation.team.domain.Team;

import java.util.List;

public class Player {
    private int id;
    private String nombre;
    private String apellidos;
    private int edad;
    private String email;
    private Team equipo;
    private List<String> posicion;
}
