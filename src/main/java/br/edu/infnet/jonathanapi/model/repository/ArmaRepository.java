package br.edu.infnet.jonathanapi.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.infnet.jonathanapi.model.domain.Arma;

@Repository
public interface ArmaRepository extends JpaRepository<Arma, Integer> {

}