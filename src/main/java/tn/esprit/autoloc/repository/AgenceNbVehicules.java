
package tn.esprit.autoloc.repository;

public record AgenceNbVehicules(
        Long idAgence,
        String nom,
        int effectif,
        Long nbVehicules,
        Long nbEmployes
) {
}
