package tn.enicarthage.banquewsrest.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import tn.enicarthage.banquewsrest.entities.Compte;

// Partie C : exposition automatique de la ressource /api/comptes
@RepositoryRestResource
public interface CompteRepository extends JpaRepository<Compte, Long> {
}
