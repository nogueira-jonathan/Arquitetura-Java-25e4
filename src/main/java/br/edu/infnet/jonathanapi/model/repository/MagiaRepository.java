package br.edu.infnet.jonathanapi.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.infnet.jonathanapi.model.domain.Magia;

@Repository
public interface MagiaRepository extends JpaRepository<Magia, Integer> {
    
    List<Magia> findByRankIgnoreCase(String rank);
    List<Magia> findByCustoManaLessThanEqual(int custoMaximo);
    List<Magia> findByNomeContainingIgnoreCase(String nome);
    List<Magia> findByRankIgnoreCaseAndCustoManaLessThanEqual(String rank, int custoMaximo);
    List<Magia> findAllByOrderByCustoManaAsc();
    List<Magia> findAllByOrderByRankAsc();
    List<Magia> findByJogadorId(Integer jogadorId);
    List<Magia> findByJogadorIdAndRank(Integer jogadorId, String rank);
    List<Magia> findByJogadorIdOrderByCustoManaAsc(Integer jogadorId);
    Long countByJogadorId(Integer jogadorId);
}