package org.formation.simplecash.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class Client {
    private final Long id;
    private final Long conseillerId;
    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;
    private final CompteCourant compteCourant;
    private final CompteEpargne compteEpargne;

    public Client(Long id,
                  Long conseillerId,
                  String nom,
                  String prenom,
                  String adresse,
                  String codePostal,
                  String ville,
                  String telephone,
                  CompteCourant compteCourant,
                  CompteEpargne compteEpargne) {
        this.id = id;
        this.conseillerId = conseillerId;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.codePostal = codePostal;
        this.ville = ville;
        this.telephone = telephone;
        this.compteCourant = compteCourant;
        this.compteEpargne = compteEpargne;
    }

    // Factory method for new clients (without id)
    public static Client createNew(Long conseillerId,
                                   String nom,
                                   String prenom,
                                   String adresse,
                                   String codePostal,
                                   String ville,
                                   String telephone,
                                   BigDecimal soldeCourant,
                                   BigDecimal soldeEpargne) {
        return new Client(
                null,
                conseillerId,
                nom,
                prenom,
                adresse,
                codePostal,
                ville,
                telephone,
                new CompteCourant(null, soldeCourant),
                new CompteEpargne(null, soldeEpargne)
        );
    }

    public Long getId() {
        return id;
    }

    public Long getConseillerId() {
        return conseillerId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public CompteCourant getCompteCourant() {
        return compteCourant;
    }

    public CompteEpargne getCompteEpargne() {
        return compteEpargne;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(id, client.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
