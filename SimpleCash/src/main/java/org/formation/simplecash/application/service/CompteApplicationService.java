package org.formation.simplecash.application.service;

import lombok.RequiredArgsConstructor;
import org.formation.simplecash.application.port.in.CompteUseCase;
import org.formation.simplecash.application.port.out.ComptePersistencePort;
import org.formation.simplecash.domain.CompteCourant;
import org.formation.simplecash.domain.CompteEpargne;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CompteApplicationService implements CompteUseCase {
    private static final BigDecimal DECOUVERT_MAX = new BigDecimal("-1000.00");

    private final ComptePersistencePort comptePersistencePort;

    @Override
    @Transactional(readOnly = true)
    public BigDecimal recupererSoldeCompteCourant(Long idCompteCourant) {
        return getCompteCourantOrThrow(idCompteCourant).getSolde();
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal recupererSoldeCompteEpargne(Long idCompteEpargne) {
        return getCompteEpargneOrThrow(idCompteEpargne).getSolde();
    }

    @Override
    public void crediterCompteCourant(Long idCompteCourant, BigDecimal montant) {
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("le montant doit etre superieur a 0");
        }
        CompteCourant compte = getCompteCourantOrThrow(idCompteCourant);
        compte.setSolde(compte.getSolde().add(montant));
        comptePersistencePort.saveCompteCourant(compte);
    }

    @Override
    public void debiterCompteCourant(Long idCompteCourant, BigDecimal montant) {
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("le montant doit etre superieur a 0");
        }
        CompteCourant compte = getCompteCourantOrThrow(idCompteCourant);
        BigDecimal nouveauSolde = compte.getSolde().subtract(montant);

        if (nouveauSolde.compareTo(DECOUVERT_MAX) < 0) {
            throw new IllegalStateException("Découvert maximal (-1000) dépassé sur le compte courant ");
        }

        compte.setSolde(nouveauSolde);
        comptePersistencePort.saveCompteCourant(compte);
    }

    @Override
    public void crediterCompteEpargne(Long idCompteEpargne, BigDecimal montant) {
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("le montant doit etre superieur a 0");
        }
        CompteEpargne compte = getCompteEpargneOrThrow(idCompteEpargne);
        compte.setSolde(compte.getSolde().add(montant));
        comptePersistencePort.saveCompteEpargne(compte);
    }

    @Override
    public void debiterCompteEpargne(Long idCompteEpargne, BigDecimal montant) {
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("le montant doit etre superieur a 0");
        }
        CompteEpargne compte = getCompteEpargneOrThrow(idCompteEpargne);
        BigDecimal nouveauSolde = compte.getSolde().subtract(montant);

        if (nouveauSolde.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalStateException("Solde insuffisant sur le compte épargne");
        }

        compte.setSolde(nouveauSolde);
        comptePersistencePort.saveCompteEpargne(compte);
    }

    @Override
    public void virementCourantVersCourant(Long idSource, Long idDestination, BigDecimal montant) {
        if (idSource.equals(idDestination)) {
            throw new IllegalArgumentException("Les comptes doivent etre differents");
        }
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("le montant doit etre superieur a 0");
        }

        CompteCourant source = getCompteCourantOrThrow(idSource);
        CompteCourant destination = getCompteCourantOrThrow(idDestination);

        BigDecimal nouveauSoldeSource = source.getSolde().subtract(montant);

        if (nouveauSoldeSource.compareTo(DECOUVERT_MAX) < 0) {
            throw new IllegalStateException("Découvert maximal (-1000) dépassé sur le compte source");
        }

        source.setSolde(nouveauSoldeSource);
        destination.setSolde(destination.getSolde().add(montant));

        comptePersistencePort.saveCompteCourant(source);
        comptePersistencePort.saveCompteCourant(destination);
    }

    private CompteCourant getCompteCourantOrThrow(Long id) {
        return comptePersistencePort.findCompteCourantById(id)
                .orElseThrow(() -> new IllegalArgumentException("Compte courant introuvable"));
    }

    private CompteEpargne getCompteEpargneOrThrow(Long id) {
        return comptePersistencePort.findCompteEpargneById(id)
                .orElseThrow(() -> new IllegalArgumentException("Compte épargne introuvable"));
    }
}
