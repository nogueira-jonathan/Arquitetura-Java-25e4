package br.edu.infnet.jonathanapi.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.infnet.jonathanapi.exceptions.InvalidDataException;
import br.edu.infnet.jonathanapi.exceptions.ResourceNotFoundException;
import br.edu.infnet.jonathanapi.model.domain.Armadura;
import br.edu.infnet.jonathanapi.model.repository.ArmaduraRepository;

@Service
public class ArmaduraService {
	
	private final ArmaduraRepository armaduraRepository;
	
	public ArmaduraService(ArmaduraRepository armaduraRepository) {
		this.armaduraRepository = armaduraRepository;
	}
	
	public Armadura incluir(Armadura armadura) {
		validarArmadura(armadura);
		return armaduraRepository.save(armadura);
	}
	
	public List<Armadura> obterLista() {
		List<Armadura> armaduras = armaduraRepository.findAll();
		if (armaduras.isEmpty()) {
			throw new ResourceNotFoundException("Nenhuma armadura cadastrada no sistema");
		}
		return armaduras;
	}
	
	public Armadura obterPorId(Integer id) {
		return armaduraRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Armadura", id));
	}
	
	public Armadura alterar(Integer id, Armadura armadura) {
		obterPorId(id);
		validarArmadura(armadura);
		armadura.setId(id);
		return armaduraRepository.save(armadura);
	}
	
	public void excluir(Integer id) {
		obterPorId(id);
		armaduraRepository.deleteById(id);
	}
	
	public List<Armadura> obterArmadurasComDefesaMinima(int defesaMinima) {
		if (defesaMinima < 0) {
			throw new InvalidDataException("defesaMinima", "não pode ser negativa");
		}
		
		List<Armadura> armaduras = armaduraRepository.findAll().stream()
			.filter(a -> a.getDefesa() >= defesaMinima)
			.toList();
		
		if (armaduras.isEmpty()) {
			throw new ResourceNotFoundException(
				String.format("Nenhuma armadura com defesa mínima de %d encontrada", defesaMinima));
		}
		return armaduras;
	}
	
	public List<Armadura> obterArmadurasPorIntervaloDefesa(int defesaMinima, int defesaMaxima) {
		if (defesaMinima < 0 || defesaMaxima < 0) {
			throw new InvalidDataException("defesa", "não pode ser negativa");
		}
		if (defesaMinima > defesaMaxima) {
			throw new InvalidDataException("defesaMinima", 
				"não pode ser maior que defesaMaxima");
		}
		
		List<Armadura> armaduras = armaduraRepository.findAll().stream()
			.filter(a -> a.getDefesa() >= defesaMinima && a.getDefesa() <= defesaMaxima)
			.toList();
		
		if (armaduras.isEmpty()) {
			throw new ResourceNotFoundException(
				String.format("Nenhuma armadura com defesa entre %d e %d encontrada", 
					defesaMinima, defesaMaxima));
		}
		return armaduras;
	}
	
	public List<Armadura> obterArmadurasMaisResistentes(int limite) {
		if (limite <= 0) {
			throw new InvalidDataException("limite", "deve ser maior que 0");
		}
		
		return armaduraRepository.findAll().stream()
			.sorted((a1, a2) -> Integer.compare(a2.getDefesa(), a1.getDefesa()))
			.limit(limite)
			.toList();
	}
	
	public List<Armadura> buscarPorNome(String nome) {
		if (nome == null || nome.trim().isEmpty()) {
			throw new InvalidDataException("nome", "não pode ser vazio");
		}
		
		List<Armadura> armaduras = armaduraRepository.findAll().stream()
			.filter(a -> a.getNome().toLowerCase().contains(nome.toLowerCase()))
			.toList();
		
		if (armaduras.isEmpty()) {
			throw new ResourceNotFoundException("Armadura", "nome contendo", nome);
		}
		return armaduras;
	}
	
	public double calcularDefesaMedia() {
		List<Armadura> armaduras = armaduraRepository.findAll();
		if (armaduras.isEmpty()) {
			return 0.0;
		}
		return armaduras.stream()
			.mapToInt(Armadura::getDefesa)
			.average()
			.orElse(0.0);
	}
	
	public Armadura obterArmaduraMaisResistente() {
		return armaduraRepository.findAll().stream()
			.max((a1, a2) -> Integer.compare(a1.getDefesa(), a2.getDefesa()))
			.orElseThrow(() -> new ResourceNotFoundException(
				"Nenhuma armadura cadastrada no sistema"));
	}
	
	public Armadura obterArmaduraMaisFraca() {
		return armaduraRepository.findAll().stream()
			.min((a1, a2) -> Integer.compare(a1.getDefesa(), a2.getDefesa()))
			.orElseThrow(() -> new ResourceNotFoundException(
				"Nenhuma armadura cadastrada no sistema"));
	}
	
	public String classificarNivelProtecao(Armadura armadura) {
		int defesa = armadura.getDefesa();
		
		if (defesa <= 5) return "Leve";
		if (defesa <= 10) return "Média";
		if (defesa <= 15) return "Pesada";
		return "Fortíssima";
	}
	
	public List<Armadura> obterPorNivelProtecao(String nivel) {
		validarNivelProtecao(nivel);
		
		List<Armadura> todasArmaduras = armaduraRepository.findAll();
		
		List<Armadura> armaduras = todasArmaduras.stream()
			.filter(a -> classificarNivelProtecao(a).equalsIgnoreCase(nivel))
			.toList();
		
		if (armaduras.isEmpty()) {
			throw new ResourceNotFoundException("Armadura", "nível de proteção", nivel);
		}
		return armaduras;
	}
	
	public boolean isAdequadaParaNivel(Armadura armadura, int nivelJogador) {
		int nivelMinimoRecomendado = armadura.getDefesa() / 2;
		return nivelJogador >= nivelMinimoRecomendado;
	}
	
	public List<Armadura> obterArmadurasAdequadasParaNivel(int nivelJogador) {
		if (nivelJogador < 1) {
			throw new InvalidDataException("nivelJogador", "deve ser maior que 0");
		}
		
		List<Armadura> armaduras = armaduraRepository.findAll().stream()
			.filter(a -> isAdequadaParaNivel(a, nivelJogador))
			.toList();
		
		if (armaduras.isEmpty()) {
			throw new ResourceNotFoundException(
				String.format("Nenhuma armadura adequada para nível %d encontrada", nivelJogador));
		}
		return armaduras;
	}
	
	private void validarArmadura(Armadura armadura) {
		if (armadura == null) {
			throw new InvalidDataException("Armadura não pode ser nula");
		}
		if (armadura.getNome() == null || armadura.getNome().trim().isEmpty()) {
			throw new InvalidDataException("nome", "não pode ser vazio");
		}
		if (armadura.getNome().length() < 3) {
			throw new InvalidDataException("nome", "deve ter no mínimo 3 caracteres");
		}
		if (armadura.getDefesa() < 0) {
			throw new InvalidDataException("defesa", "não pode ser negativa");
		}
		if (armadura.getDefesa() > 9999) {
			throw new InvalidDataException("defesa", "não pode ser maior que 9999");
		}
	}
	
	private void validarNivelProtecao(String nivel) {
		if (nivel == null || nivel.trim().isEmpty()) {
			throw new InvalidDataException("nivel", "não pode ser vazio");
		}
		
		List<String> niveisValidos = List.of("leve", "média", "media", "pesada", "fortíssima", "fortissima");
		if (!niveisValidos.contains(nivel.toLowerCase())) {
			throw new InvalidDataException("nivel", 
				"deve ser: Leve, Média, Pesada ou Fortíssima");
		}
	}
}