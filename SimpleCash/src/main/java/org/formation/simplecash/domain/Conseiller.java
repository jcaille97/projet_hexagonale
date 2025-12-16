package org.formation.simplecash.domain;

import java.util.Objects;

public class Conseiller {
    private final Long id;
    private String nom;

    public Conseiller(Long id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public static Conseiller createNew(String nom) {
        return new Conseiller(null, nom);
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Conseiller that = (Conseiller) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
