package br.edu.infnet.jonathanapi.model.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.edu.infnet.jonathanapi.exceptions.*;
import br.edu.infnet.jonathanapi.model.domain.Arma;
import br.edu.infnet.jonathanapi.model.domain.Armadura;
import br.edu.infnet.jonathanapi.model.domain.Jogador;
import br.edu.infnet.jonathanapi.model.domain.Magia;
import br.edu.infnet.jonathanapi.model.repository.JogadorRepository;
import br.edu.infnet.jonathanapi.model.repository.MagiaRepository;

@Service
public class JogadorService {
	
	private final JogadorRepository jogadorRepository;
	private final ArmaService armaService;
	private final ArmaduraService armaduraService;
	private final MagiaRepository magiaRepository;
	
	public JogadorService(JogadorRepository jogadorRepository, 
	                      ArmaService armaService,
	                      ArmaduraService armaduraService,
	                      MagiaRepository magiaRepository) {
		this.jogadorRepository = jogadorRepository;
		this.armaService = armaService;
		this.armaduraService = armaduraService;
		this.magiaRepository = magiaRepository;
	}
	
	@Transactional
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
	
	public Jogador carregarComMagias(Integer jogadorId) {
		Jogador jogador = obterPorId(jogadorId);
		List<Magia> magias = magiaRepository.findByJogadorId(jogadorId);
		jogador.setMagias(magias);
		return jogador;
	}
	
	@Transactional
	public Jogador aprenderMagia(Integer jogadorId, Magia magia) {
		Jogador jogador = obterPorId(jogadorId);
		
		List<Magia> magiasJogador = magiaRepository.findByJogadorId(jogadorId);
		boolean jaConhece = magiasJogador.stream()
			.anyMatch(m -> m.getNome().equalsIgnoreCase(magia.getNome()));
		
		if (jaConhece) {
			throw new ResourceAlreadyExistsException("O jogador já conhece a magia: " + magia.getNome());
		}
		
		jogador.aprenderMagia(magia);
		magiaRepository.save(magia);
		return jogadorRepository.save(jogador);
	}
	
	@Transactional
	public Jogador esquecerMagia(Integer jogadorId, Integer magiaId) {
		Jogador jogador = obterPorId(jogadorId);
		Magia magia = magiaRepository.findById(magiaId)
			.orElseThrow(() -> new ResourceNotFoundException("Magia", magiaId));
		
		if (magia.getJogador() == null || !magia.getJogador().getId().equals(jogadorId)) {
			throw new InvalidOperationException("Esta magia não pertence a este jogador");
		}
		
		jogador.esquecerMagia(magia);
		magiaRepository.delete(magia);
		return jogadorRepository.save(jogador);
	}
	
	public List<Magia> listarMagias(Integer jogadorId) {
		obterPorId(jogadorId);
		List<Magia> magias = magiaRepository.findByJogadorId(jogadorId);
		
		if (magias.isEmpty()) {
			throw new ResourceNotFoundException("Nenhuma magia encontrada para o jogador com ID: " + jogadorId);
		}
		
		return magias;
	}

	public List<Magia> listarMagiasPorRank(Integer jogadorId, String rank) {
		obterPorId(jogadorId);
		List<Magia> magias = magiaRepository.findByJogadorIdAndRank(jogadorId, rank.toUpperCase());
		
		if (magias.isEmpty()) {
			throw new ResourceNotFoundException("Nenhuma magia rank " + rank + " encontrada para este jogador");
		}
		
		return magias;
	}
	
	public List<Magia> listarMagiasOrdenadaPorCusto(Integer jogadorId) {
		obterPorId(jogadorId);
		return magiaRepository.findByJogadorIdOrderByCustoManaAsc(jogadorId);
	}

	public Long contarMagias(Integer jogadorId) {
		obterPorId(jogadorId);
		return magiaRepository.countByJogadorId(jogadorId);
	}

	public boolean podeUsarMagia(Integer jogadorId, Integer magiaId) {
		Jogador jogador = obterPorId(jogadorId);
		Magia magia = magiaRepository.findById(magiaId)
			.orElseThrow(() -> new ResourceNotFoundException("Magia", magiaId));
		
		if (magia.getJogador() == null || !magia.getJogador().getId().equals(jogadorId)) {
			throw new InvalidOperationException("Esta magia não pertence a este jogador");
		}
		
		return jogador.getMana() >= magia.getCustoMana();
	}
	
	@Transactional
	public Jogador usarMagia(Integer jogadorId, Integer magiaId) {
		Jogador jogador = obterPorId(jogadorId);
		Magia magia = magiaRepository.findById(magiaId)
			.orElseThrow(() -> new ResourceNotFoundException("Magia", magiaId));
		
		if (magia.getJogador() == null || !magia.getJogador().getId().equals(jogadorId)) {
			throw new InvalidOperationException("Esta magia não pertence a este jogador");
		}
		
		if (jogador.getMana() < magia.getCustoMana()) {
			throw new InsufficientResourceException("mana", magia.getCustoMana(), jogador.getMana());
		}
		
		jogador.setMana(jogador.getMana() - magia.getCustoMana());
		return jogadorRepository.save(jogador);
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
	
	@Transactional
	public Jogador alterar(Integer id, Jogador jogador) {
		obterPorId(id);
		validarJogador(jogador);
		jogador.setId(id);
		return jogadorRepository.save(jogador);
	}
	
	@Transactional
	public void excluir(Integer id) {
		obterPorId(id);
		jogadorRepository.deleteById(id);
	}
	
	@Transactional
	public Jogador equiparArma(Integer jogadorId, Integer armaId) {
		Jogador jogador = obterPorId(jogadorId);
		Arma arma = armaService.obterPorId(armaId);
		
		if (jogador.getArma() != null) {
			throw new ItemAlreadyEquippedException("Arma", jogador.getArma().getNome());
		}
		
		jogador.equiparArma(arma);
		return jogadorRepository.save(jogador);
	}
	
	@Transactional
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
	
	@Transactional
	public Jogador equiparArmadura(Integer jogadorId, Integer armaduraId) {
		Jogador jogador = obterPorId(jogadorId);
		Armadura armadura = armaduraService.obterPorId(armaduraId);
		
		if (jogador.getArmadura() != null) {
			throw new ItemAlreadyEquippedException("Armadura", jogador.getArmadura().getNome());
		}
		
		jogador.equiparArmadura(armadura);
		return jogadorRepository.save(jogador);
	}
	
	@Transactional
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
	
	@Transactional
	public Jogador recuperarMana(Integer jogadorId, int quantidade) {
		validarQuantidade(quantidade);
		Jogador jogador = obterPorId(jogadorId);
		jogador.recuperarMana(quantidade);
		return jogadorRepository.save(jogador);
	}
	
	@Transactional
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