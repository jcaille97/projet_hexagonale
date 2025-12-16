package org.formation.simplecash.application.port.out;

import org.formation.simplecash.domain.CompteCourant;
import org.formation.simplecash.domain.CompteEpargne;

import java.util.List;
import java.util.Optional;

public interface ComptePersistencePort {
    CompteCourant saveCompteCourant(CompteCourant compte);

    Optional<CompteCourant> findCompteCourantById(Long id);

    CompteEpargne saveCompteEpargne(CompteEpargne compte);

    Optional<CompteEpargne> findCompteEpargneById(Long id);

    List<CompteCourant> findAllCompteCourant();

    List<CompteEpargne> findAllCompteEpargne();
}
