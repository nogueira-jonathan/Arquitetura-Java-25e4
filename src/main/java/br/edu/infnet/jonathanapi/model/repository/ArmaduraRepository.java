package br.edu.infnet.jonathanapi.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.infnet.jonathanapi.model.domain.Armadura;

@Repository
public interface ArmaduraRepository extends JpaRepository<Armadura, Integer> {
	
}
