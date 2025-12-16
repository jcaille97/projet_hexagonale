package org.formation.simplecash.application.port.out;

import org.formation.simplecash.domain.Client;

import java.util.List;
import java.util.Optional;

public interface ClientPersistencePort {
    Client save(Client client);

    void delete(Client client);

    Optional<Client> findById(Long id);

    List<Client> findByConseillerId(Long conseillerId);
}
