package br.edu.infnet.jonathanapi.model.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.infnet.jonathanapi.model.domain.Jogador;

@Repository
public interface JogadorRepository extends JpaRepository<Jogador, Integer>{
	List<Jogador> findByNivel(int nivel);
    List<Jogador> findByVidaGreaterThan(int vida);
    Optional<Jogador> findByNomeIgnoreCase(String nome);
}
