package br.edu.infnet.jonathanapi.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.edu.infnet.jonathanapi.exceptions.InvalidDataException;
import br.edu.infnet.jonathanapi.model.domain.Arma;
import br.edu.infnet.jonathanapi.model.domain.Armadura;
import br.edu.infnet.jonathanapi.model.domain.Jogador;
import br.edu.infnet.jonathanapi.model.domain.Magia;
import br.edu.infnet.jonathanapi.model.service.JogadorService;

@RestController
@RequestMapping("/api/jogadores")
public class JogadorController {

	private final JogadorService jogadorService;

	public JogadorController(JogadorService jogadorService) {
		this.jogadorService = jogadorService;
	}

	@PostMapping
	public ResponseEntity<Jogador> incluir(@Valid @RequestBody Jogador jogador) {
		Jogador jogadorIncluido = jogadorService.incluir(jogador);
		return ResponseEntity.status(HttpStatus.CREATED).body(jogadorIncluido);
	}

	@GetMapping
	public ResponseEntity<List<Jogador>> obterLista() {
		List<Jogador> jogadores = jogadorService.obterLista();
		return ResponseEntity.ok(jogadores);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Jogador> obterPorId(@PathVariable Integer id) {
		validarId(id);
		Jogador jogador = jogadorService.obterPorId(id);
		return ResponseEntity.ok(jogador);
	}

	@GetMapping("/{id}/com-magias")
	public ResponseEntity<Jogador> obterComMagias(@PathVariable Integer id) {
		validarId(id);
		Jogador jogador = jogadorService.carregarComMagias(id);
		return ResponseEntity.ok(jogador);
	}

	@GetMapping("/nivel/{nivel}")
	public ResponseEntity<List<Jogador>> obterPorNivel(@PathVariable int nivel) {
		List<Jogador> jogadores = jogadorService.obterPorNivel(nivel);
		return ResponseEntity.ok(jogadores);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Jogador> alterar(@PathVariable Integer id, @Valid @RequestBody Jogador jogador) {
		validarId(id);
		Jogador jogadorAlterado = jogadorService.alterar(id, jogador);
		return ResponseEntity.ok(jogadorAlterado);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Integer id) {
		validarId(id);
		jogadorService.excluir(id);
		return ResponseEntity.noContent().build();
	}

	@PostMapping("/{id}/magias")
	public ResponseEntity<Jogador> aprenderMagia(
			@PathVariable Integer id,
			@Valid @RequestBody Magia magia) {
		validarId(id);
		Jogador jogador = jogadorService.aprenderMagia(id, magia);
		return ResponseEntity.status(HttpStatus.CREATED).body(jogador);
	}

	@GetMapping("/{id}/magias")
	public ResponseEntity<List<Magia>> listarMagias(@PathVariable Integer id) {
		validarId(id);
		List<Magia> magias = jogadorService.listarMagias(id);
		return ResponseEntity.ok(magias);
	}

	@GetMapping("/{id}/magias/rank/{rank}")
	public ResponseEntity<List<Magia>> listarMagiasPorRank(
			@PathVariable Integer id,
			@PathVariable String rank) {
		validarId(id);
		List<Magia> magias = jogadorService.listarMagiasPorRank(id, rank);
		return ResponseEntity.ok(magias);
	}

	@GetMapping("/{id}/magias/ordenadas")
	public ResponseEntity<List<Magia>> listarMagiasOrdenadas(@PathVariable Integer id) {
		validarId(id);
		List<Magia> magias = jogadorService.listarMagiasOrdenadaPorCusto(id);
		return ResponseEntity.ok(magias);
	}

	@GetMapping("/{id}/magias/count")
	public ResponseEntity<Long> contarMagias(@PathVariable Integer id) {
		validarId(id);
		Long quantidade = jogadorService.contarMagias(id);
		return ResponseEntity.ok(quantidade);
	}

	@DeleteMapping("/{jogadorId}/magias/{magiaId}")
	public ResponseEntity<Jogador> esquecerMagia(
			@PathVariable Integer jogadorId,
			@PathVariable Integer magiaId) {
		validarId(jogadorId);
		validarId(magiaId);
		Jogador jogador = jogadorService.esquecerMagia(jogadorId, magiaId);
		return ResponseEntity.ok(jogador);
	}

	@PostMapping("/{jogadorId}/magias/{magiaId}/usar")
	public ResponseEntity<Jogador> usarMagia(
			@PathVariable Integer jogadorId,
			@PathVariable Integer magiaId) {
		validarId(jogadorId);
		validarId(magiaId);
		Jogador jogador = jogadorService.usarMagia(jogadorId, magiaId);
		return ResponseEntity.ok(jogador);
	}

	@GetMapping("/{jogadorId}/magias/{magiaId}/pode-usar")
	public ResponseEntity<Boolean> podeUsarMagia(
			@PathVariable Integer jogadorId,
			@PathVariable Integer magiaId) {
		validarId(jogadorId);
		validarId(magiaId);
		boolean pode = jogadorService.podeUsarMagia(jogadorId, magiaId);
		return ResponseEntity.ok(pode);
	}

	@PostMapping("/{jogadorId}/equipar-arma/{armaId}")
	public ResponseEntity<Jogador> equiparArma(@PathVariable Integer jogadorId, 
	                                            @PathVariable Integer armaId) {
		validarId(jogadorId);
		validarId(armaId);
		Jogador jogador = jogadorService.equiparArma(jogadorId, armaId);
		return ResponseEntity.ok(jogador);
	}

	@DeleteMapping("/{jogadorId}/desequipar-arma")
	public ResponseEntity<Jogador> desequiparArma(@PathVariable Integer jogadorId) {
		validarId(jogadorId);
		Jogador jogador = jogadorService.desequiparArma(jogadorId);
		return ResponseEntity.ok(jogador);
	}

	@GetMapping("/{jogadorId}/arma")
	public ResponseEntity<Arma> obterArmaEquipada(@PathVariable Integer jogadorId) {
		validarId(jogadorId);
		Arma arma = jogadorService.obterArmaEquipada(jogadorId);
		return ResponseEntity.ok(arma);
	}

	@PostMapping("/{jogadorId}/equipar-armadura/{armaduraId}")
	public ResponseEntity<Jogador> equiparArmadura(@PathVariable Integer jogadorId, 
	                                                @PathVariable Integer armaduraId) {
		validarId(jogadorId);
		validarId(armaduraId);
		Jogador jogador = jogadorService.equiparArmadura(jogadorId, armaduraId);
		return ResponseEntity.ok(jogador);
	}

	@DeleteMapping("/{jogadorId}/desequipar-armadura")
	public ResponseEntity<Jogador> desequiparArmadura(@PathVariable Integer jogadorId) {
		validarId(jogadorId);
		Jogador jogador = jogadorService.desequiparArmadura(jogadorId);
		return ResponseEntity.ok(jogador);
	}

	@GetMapping("/{jogadorId}/armadura")
	public ResponseEntity<Armadura> obterArmaduraEquipada(@PathVariable Integer jogadorId) {
		validarId(jogadorId);
		Armadura armadura = jogadorService.obterArmaduraEquipada(jogadorId);
		return ResponseEntity.ok(armadura);
	}

	@PostMapping("/{jogadorId}/recuperar-mana")
	public ResponseEntity<Jogador> recuperarMana(@PathVariable Integer jogadorId, 
	                                              @RequestParam int quantidade) {
		validarId(jogadorId);
		Jogador jogador = jogadorService.recuperarMana(jogadorId, quantidade);
		return ResponseEntity.ok(jogador);
	}

	@PostMapping("/{jogadorId}/regenerar-mana")
	public ResponseEntity<Jogador> regenerarManaPassivamente(@PathVariable Integer jogadorId) {
		validarId(jogadorId);
		Jogador jogador = jogadorService.regenerarManaPassivamente(jogadorId);
		return ResponseEntity.ok(jogador);
	}

	private void validarId(Integer id) {
		if (id == null || id <= 0) {
			throw new InvalidDataException("id", "deve ser um número positivo");
		}
	}
}