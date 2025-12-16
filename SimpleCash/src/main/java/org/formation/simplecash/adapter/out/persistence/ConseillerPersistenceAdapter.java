package org.formation.simplecash.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.formation.simplecash.application.port.out.ConseillerPersistencePort;
import org.formation.simplecash.domain.Conseiller;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ConseillerPersistenceAdapter implements ConseillerPersistencePort {
    private final ConseillerJpaRepository conseillerJpaRepository;
    private final ConseillerJpaMapper conseillerJpaMapper;

    @Override
    public Conseiller save(Conseiller conseiller) {
        ConseillerJpaEntity entity = conseillerJpaMapper.toEntity(conseiller);
        ConseillerJpaEntity saved = conseillerJpaRepository.save(entity);
        return conseillerJpaMapper.toDomain(saved);
    }

    @Override
    public void delete(Conseiller conseiller) {
        ConseillerJpaEntity entity = conseillerJpaMapper.toEntity(conseiller);
        conseillerJpaRepository.delete(entity);
    }

    @Override
    public Optional<Conseiller> findById(Long id) {
        return conseillerJpaRepository.findById(id)
                .map(conseillerJpaMapper::toDomain);
    }
}
