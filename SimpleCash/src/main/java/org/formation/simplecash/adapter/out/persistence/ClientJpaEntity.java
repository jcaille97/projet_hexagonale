package org.formation.simplecash.adapter.out.persistence;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity(name = "client")
@Getter
public class ClientJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "conseiller_id")
    private ConseillerJpaEntity conseiller;

    @Setter
    private String nom;
    @Setter
    private String prenom;
    @Setter
    private String adresse;
    @Setter
    private String codePostal;
    @Setter
    private String ville;
    @Setter
    private String telephone;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "compte_courant_id")
    @Setter
    private CompteCourantJpaEntity compteCourant;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "compte_epargne_id")
    @Setter
    private CompteEpargneJpaEntity compteEpargne;

    public ClientJpaEntity() {
    }

    public ClientJpaEntity(String nom,
                           String prenom,
                           String adresse,
                           String codePostal,
                           String ville,
                           String telephone,
                           BigDecimal soldeCourant,
                           BigDecimal soldeEpargne) {
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.codePostal = codePostal;
        this.ville = ville;
        this.telephone = telephone;
        this.compteCourant = new CompteCourantJpaEntity(soldeCourant);
        this.compteEpargne = new CompteEpargneJpaEntity(soldeEpargne);
    }

    public void setConseiller(ConseillerJpaEntity conseiller) {
        this.conseiller = conseiller;
    }
}
