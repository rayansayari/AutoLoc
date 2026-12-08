package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import tn.esprit.autoloc.domain.Contrat;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ContratMapper {

    ContratDto toDto(Contrat contrat);

    List<ContratDto> toDtoList(List<Contrat> contrats);
}