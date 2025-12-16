package org.formation.simplecash.adapter.out.persistence;

import org.formation.simplecash.domain.CompteCourant;
import org.formation.simplecash.domain.CompteEpargne;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CompteJpaMapper {
    CompteCourant toCompteCourantDomain(CompteCourantJpaEntity entity);

    CompteCourantJpaEntity toCompteCourantEntity(CompteCourant domain);

    CompteEpargne toCompteEpargneDomain(CompteEpargneJpaEntity entity);

    CompteEpargneJpaEntity toCompteEpargneEntity(CompteEpargne domain);
}
