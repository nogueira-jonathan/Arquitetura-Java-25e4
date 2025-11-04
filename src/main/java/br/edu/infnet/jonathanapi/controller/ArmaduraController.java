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
import br.edu.infnet.jonathanapi.model.domain.Armadura;
import br.edu.infnet.jonathanapi.model.service.ArmaduraService;

@RestController
@RequestMapping("/api/armaduras")
public class ArmaduraController {

	private final ArmaduraService armaduraService;

	public ArmaduraController(ArmaduraService armaduraService) {
		this.armaduraService = armaduraService;
	}

	@PostMapping
	public ResponseEntity<Armadura> incluir(@Valid @RequestBody Armadura armadura) {
		Armadura armaduraIncluida = armaduraService.incluir(armadura);
		return ResponseEntity.status(HttpStatus.CREATED).body(armaduraIncluida);
	}

	@GetMapping
	public ResponseEntity<List<Armadura>> obterLista() {
		List<Armadura> armaduras = armaduraService.obterLista();
		return ResponseEntity.ok(armaduras);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Armadura> obterPorId(@PathVariable Integer id) {
		validarId(id);
		Armadura armadura = armaduraService.obterPorId(id);
		return ResponseEntity.ok(armadura);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Armadura> alterar(@PathVariable Integer id, @Valid @RequestBody Armadura armadura) {
		validarId(id);
		Armadura armaduraAlterada = armaduraService.alterar(id, armadura);
		return ResponseEntity.ok(armaduraAlterada);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Integer id) {
		validarId(id);
		armaduraService.excluir(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/defesa-minima/{defesaMinima}")
	public ResponseEntity<List<Armadura>> obterComDefesaMinima(@PathVariable int defesaMinima) {
		List<Armadura> armaduras = armaduraService.obterArmadurasComDefesaMinima(defesaMinima);
		return ResponseEntity.ok(armaduras);
	}

	@GetMapping("/intervalo-defesa")
	public ResponseEntity<List<Armadura>> obterPorIntervaloDefesa(
			@RequestParam int defesaMinima,
			@RequestParam int defesaMaxima) {
		List<Armadura> armaduras = armaduraService.obterArmadurasPorIntervaloDefesa(defesaMinima, defesaMaxima);
		return ResponseEntity.ok(armaduras);
	}

	@GetMapping("/mais-resistentes")
	public ResponseEntity<List<Armadura>> obterMaisResistentes(@RequestParam(defaultValue = "5") int limite) {
		List<Armadura> armaduras = armaduraService.obterArmadurasMaisResistentes(limite);
		return ResponseEntity.ok(armaduras);
	}

	@GetMapping("/buscar")
	public ResponseEntity<List<Armadura>> buscarPorNome(@RequestParam String nome) {
		List<Armadura> armaduras = armaduraService.buscarPorNome(nome);
		return ResponseEntity.ok(armaduras);
	}

	@GetMapping("/estatisticas/defesa-media")
	public ResponseEntity<Double> calcularDefesaMedia() {
		double defesaMedia = armaduraService.calcularDefesaMedia();
		return ResponseEntity.ok(defesaMedia);
	}

	@GetMapping("/mais-resistente")
	public ResponseEntity<Armadura> obterMaisResistente() {
		Armadura armadura = armaduraService.obterArmaduraMaisResistente();
		return ResponseEntity.ok(armadura);
	}

	@GetMapping("/mais-fraca")
	public ResponseEntity<Armadura> obterMaisFraca() {
		Armadura armadura = armaduraService.obterArmaduraMaisFraca();
		return ResponseEntity.ok(armadura);
	}

	@GetMapping("/nivel-protecao/{nivel}")
	public ResponseEntity<List<Armadura>> obterPorNivelProtecao(@PathVariable String nivel) {
		List<Armadura> armaduras = armaduraService.obterPorNivelProtecao(nivel);
		return ResponseEntity.ok(armaduras);
	}

	@GetMapping("/adequadas-nivel/{nivelJogador}")
	public ResponseEntity<List<Armadura>> obterAdequadasParaNivel(@PathVariable int nivelJogador) {
		List<Armadura> armaduras = armaduraService.obterArmadurasAdequadasParaNivel(nivelJogador);
		return ResponseEntity.ok(armaduras);
	}

	private void validarId(Integer id) {
		if (id == null || id <= 0) {
			throw new InvalidDataException("id", "deve ser um número positivo");
		}
	}
}