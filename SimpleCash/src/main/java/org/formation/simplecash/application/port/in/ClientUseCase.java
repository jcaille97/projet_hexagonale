package org.formation.simplecash.application.port.in;

import org.formation.simplecash.dto.ClientCreateDto;
import org.formation.simplecash.dto.ClientDto;
import org.formation.simplecash.dto.ClientUpdateDto;

import java.util.Optional;

public interface ClientUseCase {
    ClientDto creerClient(ClientCreateDto dto);

    boolean supprimerClient(Long idClient);

    Optional<ClientDto> modifierClient(Long idClient, ClientUpdateDto dto);

    Optional<ClientDto> recupererClient(Long idClient);
}
