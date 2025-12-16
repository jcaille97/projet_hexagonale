package org.formation.simplecash.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class CompteCourant {
    private final Long id;
    private final String numeroCompte;
    private BigDecimal solde;
    private final LocalDate dateOuverture;

    public CompteCourant(Long id, BigDecimal solde) {
        this.id = id;
        this.numeroCompte = generateNumeroCompte();
        this.solde = solde;
        this.dateOuverture = LocalDate.now();
    }

    private static String generateNumeroCompte() {
        long randomPart = ThreadLocalRandom.current()
                .nextLong(1_000_000_000L, 10_000_000_000L);
        return "CC" + randomPart;
    }

    public Long getId() {
        return id;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }

    public LocalDate getDateOuverture() {
        return dateOuverture;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CompteCourant that = (CompteCourant) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
