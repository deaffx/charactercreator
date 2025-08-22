package br.com.fiap.aicharactercreator.character;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{character.name.notblank}")
    @Size(min = 3, max = 40, message = "{character.name.size}")
    private String name;

    @NotNull(message = "{character.species.notnull}")
    @Enumerated(EnumType.STRING)
    private Species species;

    @NotNull(message = "{character.startingLevel.notnull}")
    @Min(value = 1, message = "{character.startingLevel.min}")
    @Max(value = 100, message = "{character.startingLevel.max}")
    private Integer startingLevel;

    @NotBlank(message = "{character.specialAbility.notblank}")
    @Size(max = 60, message = "{character.specialAbility.size}")
    private String specialAbility;

    @Size(max = 280, message = "{character.bio.size}")
    private String bio;

    @NotNull(message = "{character.creationDate.notnull}")
    @PastOrPresent(message = "{character.creationDate.pastorpresent}")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate creationDate;
}