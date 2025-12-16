package org.formation.simplecash.application.service;

import lombok.RequiredArgsConstructor;
import org.formation.simplecash.application.port.in.ConseillerUseCase;
import org.formation.simplecash.application.port.out.ClientPersistencePort;
import org.formation.simplecash.application.port.out.ConseillerPersistencePort;
import org.formation.simplecash.domain.Client;
import org.formation.simplecash.domain.Conseiller;
import org.formation.simplecash.dto.ClientDto;
import org.formation.simplecash.dto.ConseillerCreateDto;
import org.formation.simplecash.dto.ConseillerDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ConseillerApplicationService implements ConseillerUseCase {
    private final ConseillerPersistencePort conseillerPersistencePort;
    private final ClientPersistencePort clientPersistencePort;
    private final ConseillerMapper conseillerMapper;
    private final ClientMapper clientMapper;

    @Override
    public ConseillerDto creerConseiller(ConseillerCreateDto dto) {
        Conseiller conseiller = Conseiller.createNew(dto.nom());
        Conseiller saved = conseillerPersistencePort.save(conseiller);
        return conseillerMapper.toDto(saved);
    }

    @Override
    public void supprimerConseiller(Long idConseiller) {
        Conseiller conseiller = conseillerPersistencePort.findById(idConseiller)
                .orElseThrow(() -> new IllegalArgumentException("Le conseiller n'existe pas"));
        List<Client> clients = clientPersistencePort.findByConseillerId(idConseiller);
        if (!clients.isEmpty()) {
            throw new IllegalStateException("Impossible de supprimer le conseiller, des clients lui sont encore associés.");
        }

        conseillerPersistencePort.delete(conseiller);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<List<ClientDto>> recupererClients(Long idConseiller) {
        if (conseillerPersistencePort.findById(idConseiller).isEmpty()) {
            throw new IllegalArgumentException("Le conseiller n'existe pas");
        }
        List<ClientDto> clients = clientPersistencePort.findByConseillerId(idConseiller)
                .stream()
                .map(clientMapper::toDto)
                .toList();
        return Optional.of(clients);
    }
}
