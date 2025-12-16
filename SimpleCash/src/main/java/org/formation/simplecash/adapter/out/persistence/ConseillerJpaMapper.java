package org.formation.simplecash.adapter.out.persistence;

import org.formation.simplecash.domain.Conseiller;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ConseillerJpaMapper {
    Conseiller toDomain(ConseillerJpaEntity entity);

    ConseillerJpaEntity toEntity(Conseiller domain);
}
