package org.formation.simplecash.application.port.out;

import org.formation.simplecash.domain.Conseiller;

import java.util.Optional;

public interface ConseillerPersistencePort {
    Conseiller save(Conseiller conseiller);

    void delete(Conseiller conseiller);

    Optional<Conseiller> findById(Long id);
}
