package org.formation.simplecash.adapter.out.persistence;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "conseiller")
@Getter
@Setter
public class ConseillerJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    public ConseillerJpaEntity() {}

    public ConseillerJpaEntity(String nom) {
        this.nom = nom;
    }
}
