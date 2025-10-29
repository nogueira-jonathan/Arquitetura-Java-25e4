package br.edu.infnet.jonathanapi.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.infnet.jonathanapi.exceptions.InvalidDataException;
import br.edu.infnet.jonathanapi.exceptions.ResourceNotFoundException;
import br.edu.infnet.jonathanapi.model.domain.Magia;
import br.edu.infnet.jonathanapi.model.repository.MagiaRepository;

@Service
public class MagiaService {
	
	private final MagiaRepository magiaRepository;
	private static final List<String> RANKS_VALIDOS = List.of("S", "A", "B", "C", "D", "E", "F");
	
	public MagiaService(MagiaRepository magiaRepository) {
		this.magiaRepository = magiaRepository;
	}
	
	public Magia incluir(Magia magia) {
		validarMagia(magia);
		return magiaRepository.save(magia);
	}
	
	public List<Magia> obterLista() {
		List<Magia> magias = magiaRepository.findAll();
		if (magias.isEmpty()) {
			throw new ResourceNotFoundException("Nenhuma magia cadastrada no sistema");
		}
		return magias;
	}
	
	public Magia obterPorId(Integer id) {
		return magiaRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Magia", id));
	}
	
	public Magia alterar(Integer id, Magia magia) {
		obterPorId(id);
		validarMagia(magia);
		magia.setId(id);
		return magiaRepository.save(magia);
	}
	
	public void excluir(Integer id) {
		obterPorId(id);
		magiaRepository.deleteById(id);
	}
	
	public List<Magia> obterPorRank(String rank) {
		validarRank(rank);
		List<Magia> magias = magiaRepository.findByRankIgnoreCase(rank);
		if (magias.isEmpty()) {
			throw new ResourceNotFoundException("Magia", "rank", rank);
		}
		return magias;
	}
	
	public List<Magia> obterPorCustoMaximo(int custoMaximo) {
		validarCustoMaximo(custoMaximo);
		List<Magia> magias = magiaRepository.findByCustoManaLessThanEqual(custoMaximo);
		if (magias.isEmpty()) {
			throw new ResourceNotFoundException(
				String.format("Nenhuma magia com custo máximo de %d encontrada", custoMaximo));
		}
		return magias;
	}
	
	private void validarMagia(Magia magia) {
		if (magia == null) {
			throw new InvalidDataException("Magia não pode ser nula");
		}
		if (magia.getNome() == null || magia.getNome().trim().isEmpty()) {
			throw new InvalidDataException("nome", "não pode ser vazio");
		}
		if (magia.getNome().length() < 3) {
			throw new InvalidDataException("nome", "deve ter no mínimo 3 caracteres");
		}
		if (magia.getCustoMana() < 0) {
			throw new InvalidDataException("custoMana", "não pode ser negativo");
		}
		if (magia.getCustoMana() > 10000) {
			throw new InvalidDataException("custoMana", "não pode ser maior que 10000");
		}
		if (magia.getRank() == null || magia.getRank().trim().isEmpty()) {
			throw new InvalidDataException("rank", "não pode ser vazio");
		}
		if (!RANKS_VALIDOS.contains(magia.getRank().toUpperCase())) {
			throw new InvalidDataException("rank", 
				"deve ser um dos seguintes valores: S, A, B, C, D, E, F");
		}
	}
	
	private void validarRank(String rank) {
		if (rank == null || rank.trim().isEmpty()) {
			throw new InvalidDataException("rank", "não pode ser vazio");
		}
		if (!RANKS_VALIDOS.contains(rank.toUpperCase())) {
			throw new InvalidDataException("rank", 
				"deve ser um dos seguintes valores: S, A, B, C, D, E, F");
		}
	}
	
	private void validarCustoMaximo(int custoMaximo) {
		if (custoMaximo < 0) {
			throw new InvalidDataException("custoMaximo", "não pode ser negativo");
		}
		if (custoMaximo > 10000) {
			throw new InvalidDataException("custoMaximo", "não pode ser maior que 10000");
		}
	}
}