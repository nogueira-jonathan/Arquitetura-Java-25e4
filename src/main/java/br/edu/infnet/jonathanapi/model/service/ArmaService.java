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
	
	public List<Arma> obterArmasPorCategoria(String categoria) {
		validarCategoria(categoria);
		List<Arma> armas = armaRepository.findAll().stream()
			.filter(a -> a.getCategoria() != null && 
			            a.getCategoria().equalsIgnoreCase(categoria))
			.toList();
		
		if (armas.isEmpty()) {
			throw new ResourceNotFoundException("Arma", "categoria", categoria);
		}
		return armas;
	}
	
	public List<Arma> obterArmasComDanoMinimo(int danoMinimo) {
		if (danoMinimo < 0) {
			throw new InvalidDataException("danoMinimo", "não pode ser negativo");
		}
		
		List<Arma> armas = armaRepository.findAll().stream()
			.filter(a -> a.getDano() >= danoMinimo)
			.toList();
		
		if (armas.isEmpty()) {
			throw new ResourceNotFoundException(
				String.format("Nenhuma arma com dano mínimo de %d encontrada", danoMinimo));
		}
		return armas;
	}
	
	public List<Arma> obterArmasPorIntervaloDano(int danoMinimo, int danoMaximo) {
		if (danoMinimo < 0 || danoMaximo < 0) {
			throw new InvalidDataException("dano", "não pode ser negativo");
		}
		if (danoMinimo > danoMaximo) {
			throw new InvalidDataException("danoMinimo", 
				"não pode ser maior que danoMaximo");
		}
		
		List<Arma> armas = armaRepository.findAll().stream()
			.filter(a -> a.getDano() >= danoMinimo && a.getDano() <= danoMaximo)
			.toList();
		
		if (armas.isEmpty()) {
			throw new ResourceNotFoundException(
				String.format("Nenhuma arma com dano entre %d e %d encontrada", 
					danoMinimo, danoMaximo));
		}
		return armas;
	}
	
	public List<Arma> obterArmasMaisPoderosas(int limite) {
		if (limite <= 0) {
			throw new InvalidDataException("limite", "deve ser maior que 0");
		}
		
		return armaRepository.findAll().stream()
			.sorted((a1, a2) -> Integer.compare(a2.getDano(), a1.getDano()))
			.limit(limite)
			.toList();
	}
	
	public List<Arma> buscarPorNome(String nome) {
		if (nome == null || nome.trim().isEmpty()) {
			throw new InvalidDataException("nome", "não pode ser vazio");
		}
		
		List<Arma> armas = armaRepository.findAll().stream()
			.filter(a -> a.getNome().toLowerCase().contains(nome.toLowerCase()))
			.toList();
		
		if (armas.isEmpty()) {
			throw new ResourceNotFoundException("Arma", "nome contendo", nome);
		}
		return armas;
	}
	
	public double calcularDanoMedio() {
		List<Arma> armas = armaRepository.findAll();
		if (armas.isEmpty()) {
			return 0.0;
		}
		return armas.stream()
			.mapToInt(Arma::getDano)
			.average()
			.orElse(0.0);
	}
	
	public Arma obterArmaMaisPoderosa() {
		return armaRepository.findAll().stream()
			.max((a1, a2) -> Integer.compare(a1.getDano(), a2.getDano()))
			.orElseThrow(() -> new ResourceNotFoundException(
				"Nenhuma arma cadastrada no sistema"));
	}
	
	public Arma obterArmaMaisFraca() {
		return armaRepository.findAll().stream()
			.min((a1, a2) -> Integer.compare(a1.getDano(), a2.getDano()))
			.orElseThrow(() -> new ResourceNotFoundException(
				"Nenhuma arma cadastrada no sistema"));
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
	
	private void validarCategoria(String categoria) {
		if (categoria == null || categoria.trim().isEmpty()) {
			throw new InvalidDataException("categoria", "não pode ser vazia");
		}
		
		List<String> categoriasValidas = List.of("leve", "pesada", "média", "media");
		if (!categoriasValidas.contains(categoria.toLowerCase())) {
			throw new InvalidDataException("categoria", 
				"deve ser: leve, média ou pesada");
		}
	}
}