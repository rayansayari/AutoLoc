package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import tn.esprit.autoloc.web.dto.VehiculeMapper;

import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    @GetMapping
    public List<VehiculeDto> findAll() {
        return vehiculeMapper.toDtoList(vehiculeService.findAll());
    }

    @GetMapping("/{id}")
    public VehiculeDto findById(@PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.findById(id));
    }

    // Étape 7 : tarif minimum (keywords)
    @GetMapping("/tarif-min")
    public List<VehiculeDto> findByTarifMin(@RequestParam double tarif) {
        return vehiculeMapper.toDtoList(vehiculeService.findByTarifMin(tarif));
    }

    // Étape 10 : par immatriculation (JPQL)
    @GetMapping("/immatriculation/{immat}")
    public VehiculeDto findByImmatriculation(@PathVariable String immat) {
        return vehiculeMapper.toDto(vehiculeService.findByImmatriculation(immat));
    }

    // Étape 11 : effectif de l'agence >= min
    @GetMapping("/agence-effectif")
    public List<VehiculeDto> findByEffectifAgenceMin(@RequestParam int min) {
        return vehiculeMapper.toDtoList(vehiculeService.findByEffectifAgenceMin(min));
    }

    // Étape 12 : liste des marques
    @GetMapping("/marques")
    public List<String> findMarques() {
        return vehiculeService.findMarques();
    }

    // Étape 13 : tarif supérieur à la moyenne
    @GetMapping("/tarif-superieur-moyenne")
    public List<VehiculeDto> findTarifSuperieurMoyenne() {
        return vehiculeMapper.toDtoList(vehiculeService.findTarifSuperieurMoyenne());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDto create(@Valid @RequestBody VehiculeDto dto) {
        return vehiculeMapper.toDto(vehiculeService.create(vehiculeMapper.toEntity(dto)));
    }

    // Étape 16 : véhicule par défaut
    @PostMapping("/defaut")
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDto creerVehiculeParDefaut() {
        return vehiculeMapper.toDto(vehiculeService.creerVehiculeParDefaut());
    }

    @PutMapping("/{id}")
    public VehiculeDto update(@PathVariable Long id, @Valid @RequestBody VehiculeDto dto) {
        return vehiculeMapper.toDto(vehiculeService.update(id, vehiculeMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @PutMapping("/{id}/desaffecter")
    public VehiculeDto desaffecter(@PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.desaffecterAgence(id));
    }

    @PutMapping("/{idVehicule}/affecter/{idAgence}")
    public VehiculeDto affecter(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeMapper.toDto(vehiculeService.affecterAgence(idVehicule, idAgence));
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public VehiculeDto affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeMapper.toDto(vehiculeService.affecterEquipement(idVehicule, idEquipement));
    }
}