package br.edu.infnet.jonathanapi.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.infnet.jonathanapi.exceptions.InvalidDataException;
import br.edu.infnet.jonathanapi.exceptions.ResourceNotFoundException;
import br.edu.infnet.jonathanapi.model.domain.Arma;
import br.edu.infnet.jonathanapi.model.repository.ArmaRepository;

@Service
public class ArmaService {
	
	private final ArmaRepository armaRepository;
	
	public ArmaService(ArmaRepository armaRepository) {
		this.armaRepository = armaRepository;
	}
	
	public Arma incluir(Arma arma) {
		validarArma(arma);
		return armaRepository.save(arma);
	}
	
	public List<Arma> obterLista() {
		List<Arma> armas = armaRepository.findAll();
		if (armas.isEmpty()) {
			throw new ResourceNotFoundException("Nenhuma arma cadastrada no sistema");
		}
		return armas;
	}
	
	public Arma obterPorId(Integer id) {
		return armaRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Arma", id));
	}
	
	public Arma alterar(Integer id, Arma arma) {
		obterPorId(id);
		validarArma(arma);
		arma.setId(id);
		return armaRepository.save(arma);
	}
	
	public void excluir(Integer id) {
		obterPorId(id);
		armaRepository.deleteById(id);
	}
	
	private void validarArma(Arma arma) {
		if (arma == null) {
			throw new InvalidDataException("Arma não pode ser nula");
		}
		if (arma.getNome() == null || arma.getNome().trim().isEmpty()) {
			throw new InvalidDataException("nome", "não pode ser vazio");
		}
		if (arma.getNome().length() < 3) {
			throw new InvalidDataException("nome", "deve ter no mínimo 3 caracteres");
		}
		if (arma.getDano() < 0) {
			throw new InvalidDataException("dano", "não pode ser negativo");
		}
		if (arma.getDano() > 9999) {
			throw new InvalidDataException("dano", "não pode ser maior que 9999");
		}
	}
}