package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Repository
public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByNom(String nom);

    List<Agence> findByAdresseContainingIgnoreCase(String partie);

    @Query("""
            SELECT new tn.esprit.autoloc.repository.AgenceNbVehicules(
                a.idAgence, a.nom, a.effectif,
                COUNT(DISTINCT v.idVehicule), COUNT(DISTINCT e.idEmploye))
            FROM Agence a
            LEFT JOIN a.vehicules v
            LEFT JOIN a.employes e
            GROUP BY a.idAgence, a.nom, a.effectif
            """)
    List<AgenceNbVehicules> findAgencesAvecNbVehicules();
}