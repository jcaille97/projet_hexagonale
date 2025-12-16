package org.formation.simplecash.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.formation.simplecash.application.port.out.ClientPersistencePort;
import org.formation.simplecash.domain.Client;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ClientPersistenceAdapter implements ClientPersistencePort {
    private final ClientJpaRepository clientJpaRepository;
    private final ClientJpaMapper clientJpaMapper;

    @Override
    public Client save(Client client) {
        ClientJpaEntity entity = clientJpaMapper.toEntity(client);
        ClientJpaEntity saved = clientJpaRepository.save(entity);
        return clientJpaMapper.toDomain(saved);
    }

    @Override
    public void delete(Client client) {
        ClientJpaEntity entity = clientJpaMapper.toEntity(client);
        clientJpaRepository.delete(entity);
    }

    @Override
    public Optional<Client> findById(Long id) {
        return clientJpaRepository.findById(id)
                .map(clientJpaMapper::toDomain);
    }

    @Override
    public List<Client> findByConseillerId(Long conseillerId) {
        return clientJpaRepository.findByConseillerId(conseillerId)
                .stream()
                .map(clientJpaMapper::toDomain)
                .toList();
    }
}
