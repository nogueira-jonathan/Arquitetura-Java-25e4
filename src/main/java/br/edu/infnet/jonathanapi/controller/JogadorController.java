package br.edu.infnet.jonathanapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.infnet.jonathanapi.exceptions.InvalidDataException;
import br.edu.infnet.jonathanapi.model.domain.Arma;
import br.edu.infnet.jonathanapi.model.domain.Armadura;
import br.edu.infnet.jonathanapi.model.domain.Jogador;
import br.edu.infnet.jonathanapi.model.service.JogadorService;

@RestController
@RequestMapping("/api/jogadores")
public class JogadorController {

	private final JogadorService jogadorService;

	public JogadorController(JogadorService jogadorService) {
		this.jogadorService = jogadorService;
	}

	@PostMapping
	public ResponseEntity<Jogador> incluir(@RequestBody Jogador jogador) {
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

	@GetMapping("/nivel/{nivel}")
	public ResponseEntity<List<Jogador>> obterPorNivel(@PathVariable int nivel) {
		List<Jogador> jogadores = jogadorService.obterPorNivel(nivel);
		return ResponseEntity.ok(jogadores);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Jogador> alterar(@PathVariable Integer id, @RequestBody Jogador jogador) {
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