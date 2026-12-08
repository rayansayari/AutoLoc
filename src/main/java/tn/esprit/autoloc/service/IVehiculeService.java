package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {
    double calculTarif(Vehicule vehicule, int nbJours, VehiculeOffre offre);

    Vehicule desaffecterAgence(Long idVehicule);

    Vehicule affecterAgence(Long idVehicule, Long idAgence);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> findByTarifMin(double tarif);

    Vehicule findByImmatriculation(String immat);

    List<Vehicule> findByEffectifAgenceMin(int effectif);

    List<String> findMarques();

    List<Vehicule> findTarifSuperieurMoyenne();

    Vehicule creerVehiculeParDefaut();
}