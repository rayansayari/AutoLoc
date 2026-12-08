package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Contrat;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IContratRepository extends JpaRepository<Contrat, Long> {

    @Query("SELECT c FROM Contrat c WHERE c.dateSignature >= :debut AND c.dateSignature < :fin")
    List<Contrat> findBySignatureEntre(@Param("debut") LocalDate debut, @Param("fin") LocalDate fin);
}