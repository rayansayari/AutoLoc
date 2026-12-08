package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface IAgenceService extends IGenericService<Agence, Long>, IAgenceSimulationService {
    boolean hasVehicules(Long id);

    Agence ajouterEmployes(Long id, Agence agence);

    Agence findByNom(String nom);

    List<Agence> findByAdresse(String adresse);
}