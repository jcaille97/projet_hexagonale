package org.formation.simplecash.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.formation.simplecash.application.port.out.ComptePersistencePort;
import org.formation.simplecash.domain.CompteCourant;
import org.formation.simplecash.domain.CompteEpargne;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ComptePersistenceAdapter implements ComptePersistencePort {
    private final CompteCourantJpaRepository compteCourantJpaRepository;
    private final CompteEpargneJpaRepository compteEpargneJpaRepository;
    private final CompteJpaMapper compteJpaMapper;

    @Override
    public CompteCourant saveCompteCourant(CompteCourant compte) {
        CompteCourantJpaEntity entity = compteJpaMapper.toCompteCourantEntity(compte);
        CompteCourantJpaEntity saved = compteCourantJpaRepository.save(entity);
        return compteJpaMapper.toCompteCourantDomain(saved);
    }

    @Override
    public Optional<CompteCourant> findCompteCourantById(Long id) {
        return compteCourantJpaRepository.findById(id)
                .map(compteJpaMapper::toCompteCourantDomain);
    }

    @Override
    public CompteEpargne saveCompteEpargne(CompteEpargne compte) {
        CompteEpargneJpaEntity entity = compteJpaMapper.toCompteEpargneEntity(compte);
        CompteEpargneJpaEntity saved = compteEpargneJpaRepository.save(entity);
        return compteJpaMapper.toCompteEpargneDomain(saved);
    }

    @Override
    public Optional<CompteEpargne> findCompteEpargneById(Long id) {
        return compteEpargneJpaRepository.findById(id)
                .map(compteJpaMapper::toCompteEpargneDomain);
    }

    @Override
    public List<CompteCourant> findAllCompteCourant() {
        return compteCourantJpaRepository.findAll()
                .stream()
                .map(compteJpaMapper::toCompteCourantDomain)
                .toList();
    }

    @Override
    public List<CompteEpargne> findAllCompteEpargne() {
        return compteEpargneJpaRepository.findAll()
                .stream()
                .map(compteJpaMapper::toCompteEpargneDomain)
                .toList();
    }
}
