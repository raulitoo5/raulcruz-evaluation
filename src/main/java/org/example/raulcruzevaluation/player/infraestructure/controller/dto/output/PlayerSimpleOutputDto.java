package org.example.raulcruzevaluation.player.infraestructure.controller.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerSimpleOutputDto {
    private String nombre;
    private String apellidos;
    private Integer edad;
    private String email;

    private List<String> posicion;
}
