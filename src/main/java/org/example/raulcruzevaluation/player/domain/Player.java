package org.example.raulcruzevaluation.player.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.example.raulcruzevaluation.team.domain.Team;
import org.example.raulcruzevaluation.utils.Messages;

import java.util.List;

@Data
@Table(name = "players")
@Entity
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = Messages.NOMBRE_NOT_NULL)
    private String name;

    @NotBlank(message = Messages.APELLIDOS_NOT_NULL)
    private String surnames;

    @Min(value = 0, message = Messages.EDAD_NOT_NEGATIVE)
    @NotNull(message = Messages.EDAD_NOT_NULL)
    private Integer age;

    @Email( message = Messages.INCORRECT_EMAIL_FORMAT)
    @NotBlank(message = Messages.EMAIL_NOT_NULL)
    private String email;

    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private Team team;

    private List<String> position;
}
