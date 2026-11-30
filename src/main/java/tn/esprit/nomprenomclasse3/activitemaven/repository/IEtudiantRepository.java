package tn.esprit.nomprenomclasse3.activitemaven.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.nomprenomclasse3.activitemaven.entities.Etudiant;

public interface IEtudiantRepository extends JpaRepository<Etudiant, Long> {
}
