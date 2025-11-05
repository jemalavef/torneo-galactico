package com.torneo.galactico.torneo_galactico.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Combat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Species specie1;

    @ManyToOne
    private Species specie2;

    @ManyToOne
    private Species winner;

    private LocalDateTime date = LocalDateTime.now();
}
