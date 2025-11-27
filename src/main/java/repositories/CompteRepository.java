package repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import entities.Compte;

public interface CompteRepository extends JpaRepository<Compte, Long>{

}
