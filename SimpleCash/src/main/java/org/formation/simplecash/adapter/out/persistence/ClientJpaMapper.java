package org.formation.simplecash.adapter.out.persistence;

import org.formation.simplecash.domain.Client;
import org.formation.simplecash.domain.CompteCourant;
import org.formation.simplecash.domain.CompteEpargne;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ClientJpaMapper {
    @Mapping(target = "conseillerId", source = "conseiller.id")
    @Mapping(target = "compteCourant", source = "compteCourant")
    @Mapping(target = "compteEpargne", source = "compteEpargne")
    Client toDomain(ClientJpaEntity entity);

    @Mapping(target = "conseiller", ignore = true)
    @Mapping(target = "compteCourant", source = "compteCourant")
    @Mapping(target = "compteEpargne", source = "compteEpargne")
    ClientJpaEntity toEntity(Client domain);

    CompteCourant toCompteCourantDomain(CompteCourantJpaEntity entity);

    CompteCourantJpaEntity toCompteCourantEntity(CompteCourant domain);

    CompteEpargne toCompteEpargneDomain(CompteEpargneJpaEntity entity);

    CompteEpargneJpaEntity toCompteEpargneEntity(CompteEpargne domain);
}
