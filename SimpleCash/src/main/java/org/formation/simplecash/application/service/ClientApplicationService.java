package org.formation.simplecash.application.service;

import lombok.RequiredArgsConstructor;
import org.formation.simplecash.application.port.in.ClientUseCase;
import org.formation.simplecash.application.port.out.ClientPersistencePort;
import org.formation.simplecash.application.port.out.ConseillerPersistencePort;
import org.formation.simplecash.domain.Client;
import org.formation.simplecash.domain.Conseiller;
import org.formation.simplecash.dto.ClientCreateDto;
import org.formation.simplecash.dto.ClientDto;
import org.formation.simplecash.dto.ClientUpdateDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientApplicationService implements ClientUseCase {
    private final ClientPersistencePort clientPersistencePort;
    private final ConseillerPersistencePort conseillerPersistencePort;
    private final ClientMapper clientMapper;

    @Override
    public ClientDto creerClient(ClientCreateDto dto) {
        Conseiller conseiller = conseillerPersistencePort.findById(dto.conseillerId())
                .orElseThrow(() -> new IllegalArgumentException("Conseiller introuvable"));

        int nbClients = clientPersistencePort.findByConseillerId(dto.conseillerId()).size();
        if (nbClients >= 10) {
            throw new IllegalStateException("Le conseiller a déjà 10 clients.");
        }

        Client client = Client.createNew(
                dto.conseillerId(),
                dto.nom(),
                dto.prenom(),
                dto.adresse(),
                dto.codePostal(),
                dto.ville(),
                dto.telephone(),
                dto.soldeCompteCourant(),
                dto.soldeCompteEpargne()
        );

        Client saved = clientPersistencePort.save(client);
        return clientMapper.toDto(saved);
    }

    @Override
    public boolean supprimerClient(Long idClient) {
        return clientPersistencePort.findById(idClient)
                .map(client -> {
                    BigDecimal soldeCourant = client.getCompteCourant().getSolde();
                    BigDecimal soldeEpargne = client.getCompteEpargne().getSolde();

                    if (soldeCourant.compareTo(BigDecimal.ZERO) != 0
                            || soldeEpargne.compareTo(BigDecimal.ZERO) != 0) {
                        throw new IllegalStateException("Impossible de supprimer le client; comptes non soldés.");
                    }

                    clientPersistencePort.delete(client);
                    return true;
                })
                .orElse(false);
    }

    @Override
    public Optional<ClientDto> modifierClient(Long idClient, ClientUpdateDto dto) {
        return clientPersistencePort.findById(idClient).map(client -> {
            clientMapper.updateEntity(client, dto);
            return clientMapper.toDto(client);
        });
    }

    @Override
    public Optional<ClientDto> recupererClient(Long idClient) {
        return clientPersistencePort.findById(idClient).map(clientMapper::toDto);
    }
}
