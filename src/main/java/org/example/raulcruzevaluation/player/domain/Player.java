package org.example.raulcruzevaluation.player.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.example.raulcruzevaluation.team.domain.Team;
import org.example.raulcruzevaluation.utils.Messages;

import java.util.List;

@Data
@Table(name = "jugadores")
@Entity
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = Messages.NOMBRE_NOT_NULL)
    private String nombre;

    @NotBlank(message = Messages.APELLIDOS_NOT_NULL)
    private String apellidos;

    @Min(value = 0, message = Messages.EDAD_NOT_NEGATIVE)
    @NotNull(message = Messages.EDAD_NOT_NULL)
    private Integer edad;

    @Email( message = Messages.INCORRECT_EMAIL_FORMAT)
    @NotBlank(message = Messages.EMAIL_NOT_NULL)
    private String email;

    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private Team equipo;

    private List<String> posicion;
}
