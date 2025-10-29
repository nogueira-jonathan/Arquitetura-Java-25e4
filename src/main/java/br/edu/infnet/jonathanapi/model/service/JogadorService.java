package br.edu.infnet.jonathanapi.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.infnet.jonathanapi.exceptions.*;
import br.edu.infnet.jonathanapi.model.domain.Arma;
import br.edu.infnet.jonathanapi.model.domain.Armadura;
import br.edu.infnet.jonathanapi.model.domain.Jogador;
import br.edu.infnet.jonathanapi.model.repository.JogadorRepository;

@Service
public class JogadorService {
	
	private final JogadorRepository jogadorRepository;
	private final ArmaService armaService;
	private final ArmaduraService armaduraService;
	
	public JogadorService(JogadorRepository jogadorRepository, 
	                      ArmaService armaService,
	                      ArmaduraService armaduraService) {
		this.jogadorRepository = jogadorRepository;
		this.armaService = armaService;
		this.armaduraService = armaduraService;
	}
	
	public Jogador incluir(Jogador jogador) {
		validarJogador(jogador);
		return jogadorRepository.save(jogador);
	}
	
	public List<Jogador> obterLista() {
		List<Jogador> jogadores = jogadorRepository.findAll();
		if (jogadores.isEmpty()) {
			throw new ResourceNotFoundException("Nenhum jogador cadastrado no sistema");
		}
		return jogadores;
	}
	
	public Jogador obterPorId(Integer id) {
		return jogadorRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Jogador", id));
	}
	
	public List<Jogador> obterPorNivel(int nivel) {
		validarNivel(nivel);
		List<Jogador> jogadores = jogadorRepository.findAll().stream()
			.filter(j -> j.getNivel() == nivel)
			.toList();
		
		if (jogadores.isEmpty()) {
			throw new ResourceNotFoundException("Jogador", "nível", nivel);
		}
		return jogadores;
	}
	
	public Jogador alterar(Integer id, Jogador jogador) {
		obterPorId(id);
		validarJogador(jogador);
		jogador.setId(id);
		return jogadorRepository.save(jogador);
	}
	
	public void excluir(Integer id) {
		obterPorId(id);
		jogadorRepository.deleteById(id);
	}
	
	public Jogador equiparArma(Integer jogadorId, Integer armaId) {
		Jogador jogador = obterPorId(jogadorId);
		Arma arma = armaService.obterPorId(armaId);
		
		if (jogador.getArma() != null) {
			throw new ItemAlreadyEquippedException("Arma", jogador.getArma().getNome());
		}
		
		jogador.equiparArma(arma);
		return jogadorRepository.save(jogador);
	}
	
	public Jogador desequiparArma(Integer jogadorId) {
		Jogador jogador = obterPorId(jogadorId);
		
		if (jogador.getArma() == null) {
			throw new ItemNotEquippedException("Arma");
		}
		
		jogador.equiparArma(null);
		return jogadorRepository.save(jogador);
	}
	
	public Arma obterArmaEquipada(Integer jogadorId) {
		Jogador jogador = obterPorId(jogadorId);
		Arma arma = jogador.getArma();
		
		if (arma == null) {
			throw new ItemNotEquippedException("Arma");
		}
		
		return arma;
	}
	
	public Jogador equiparArmadura(Integer jogadorId, Integer armaduraId) {
		Jogador jogador = obterPorId(jogadorId);
		Armadura armadura = armaduraService.obterPorId(armaduraId);
		
		if (jogador.getArmadura() != null) {
			throw new ItemAlreadyEquippedException("Armadura", jogador.getArmadura().getNome());
		}
		
		jogador.equiparArmadura(armadura);
		return jogadorRepository.save(jogador);
	}
	
	public Jogador desequiparArmadura(Integer jogadorId) {
		Jogador jogador = obterPorId(jogadorId);
		
		if (jogador.getArmadura() == null) {
			throw new ItemNotEquippedException("Armadura");
		}
		
		jogador.equiparArmadura(null);
		return jogadorRepository.save(jogador);
	}
	
	public Armadura obterArmaduraEquipada(Integer jogadorId) {
		Jogador jogador = obterPorId(jogadorId);
		Armadura armadura = jogador.getArmadura();
		
		if (armadura == null) {
			throw new ItemNotEquippedException("Armadura");
		}
		
		return armadura;
	}
	
	public Jogador recuperarMana(Integer jogadorId, int quantidade) {
		validarQuantidade(quantidade);
		Jogador jogador = obterPorId(jogadorId);
		jogador.recuperarMana(quantidade);
		return jogadorRepository.save(jogador);
	}
	
	public Jogador regenerarManaPassivamente(Integer jogadorId) {
		Jogador jogador = obterPorId(jogadorId);
		jogador.regenerarManaPassivamente();
		return jogadorRepository.save(jogador);
	}
	
	public List<Jogador> obterJogadoresVivos() {
		return jogadorRepository.findAll().stream()
			.filter(j -> j.getVida() > 0)
			.toList();
	}
	
	public Jogador obterPorNome(String nome) {
		return jogadorRepository.findAll().stream()
			.filter(j -> j.getNome().equalsIgnoreCase(nome))
			.findFirst()
			.orElse(null);
	}
	
	
	private void validarJogador(Jogador jogador) {
		if (jogador == null) {
			throw new InvalidDataException("Jogador não pode ser nulo");
		}
		if (jogador.getNome() == null || jogador.getNome().trim().isEmpty()) {
			throw new InvalidDataException("nome", "não pode ser vazio");
		}
		if (jogador.getNome().length() < 3) {
			throw new InvalidDataException("nome", "deve ter no mínimo 3 caracteres");
		}
		validarNivel(jogador.getNivel());
		if (jogador.getVida() < 0) {
			throw new InvalidDataException("vida", "não pode ser negativo");
		}
		if (jogador.getMana() < 0) {
			throw new InvalidDataException("mana", "não pode ser negativo");
		}
	}
	
	private void validarNivel(int nivel) {
		if (nivel < 1) {
			throw new InvalidDataException("nivel", "deve ser maior que 0");
		}
		if (nivel > 100) {
			throw new InvalidDataException("nivel", "não pode ser maior que 100");
		}
	}
	
	private void validarQuantidade(int quantidade) {
		if (quantidade <= 0) {
			throw new InvalidDataException("quantidade", "deve ser maior que 0");
		}
		if (quantidade > 10000) {
			throw new InvalidDataException("quantidade", "não pode ser maior que 10000");
		}
	}
}