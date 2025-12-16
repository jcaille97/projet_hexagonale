package org.formation.simplecash.application.service;

import org.formation.simplecash.domain.Client;
import org.formation.simplecash.dto.ClientDto;
import org.formation.simplecash.dto.ClientUpdateDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ClientMapper {
    @Mapping(target = "conseillerId", source = "conseillerId")
    @Mapping(target = "numeroCompteCourant", source = "compteCourant.numeroCompte")
    @Mapping(target = "soldeCompteCourant", source = "compteCourant.solde")
    @Mapping(target = "numeroCompteEpargne", source = "compteEpargne.numeroCompte")
    @Mapping(target = "soldeCompteEpargne", source = "compteEpargne.solde")
    ClientDto toDto(Client client);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "conseillerId", ignore = true)
    @Mapping(target = "compteCourant", ignore = true)
    @Mapping(target = "compteEpargne", ignore = true)
    void updateEntity(@MappingTarget Client client, ClientUpdateDto dto);
}
