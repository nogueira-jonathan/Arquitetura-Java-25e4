package br.edu.infnet.jonathanapi.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.edu.infnet.jonathanapi.model.domain.Inimigo;

@Repository
public interface InimigoRepository extends JpaRepository<Inimigo, Integer> {

    List<Inimigo> findByVidaBetween(int vidaMinima, int vidaMaxima);    
    List<Inimigo> findByVidaGreaterThan(int vida);
    List<Inimigo> findByNomeContainingIgnoreCase(String nome);
    
    @Query(value = "SELECT * FROM inimigo ORDER BY RANDOM() LIMIT 1", nativeQuery = true)
    Inimigo findRandomInimigo();
}