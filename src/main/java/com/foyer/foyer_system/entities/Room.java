package com.foyer.foyer_system.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;


import java.util.List;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le numéro de chambre est obligatoire.")
    private String roomNumber;

    @Min(value = 1, message = "La capacité doit être d'au moins 1")
    private int capacity;

    @Enumerated(EnumType.STRING)
    private RoomType type;

    private Integer floor;

    @OneToMany(mappedBy= "room")
    private List<Affectation> affectations;
}
