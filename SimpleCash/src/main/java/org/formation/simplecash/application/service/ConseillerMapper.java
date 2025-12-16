package org.formation.simplecash.application.service;

import org.formation.simplecash.domain.Conseiller;
import org.formation.simplecash.dto.ConseillerCreateDto;
import org.formation.simplecash.dto.ConseillerDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ConseillerMapper {
    ConseillerDto toDto(Conseiller conseiller);

    @Mapping(target = "id", ignore = true)
    Conseiller toEntity(ConseillerCreateDto dto);
}
