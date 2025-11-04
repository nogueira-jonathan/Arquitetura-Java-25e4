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
import br.edu.infnet.jonathanapi.model.service.ArmaService;

@RestController
@RequestMapping("/api/armas")
public class ArmaController {

	private final ArmaService armaService;

	public ArmaController(ArmaService armaService) {
		this.armaService = armaService;
	}

	@PostMapping
	public ResponseEntity<Arma> incluir(@Valid @RequestBody Arma arma) {
		Arma armaIncluida = armaService.incluir(arma);
		return ResponseEntity.status(HttpStatus.CREATED).body(armaIncluida);
	}

	@GetMapping
	public ResponseEntity<List<Arma>> obterLista() {
		List<Arma> armas = armaService.obterLista();
		return ResponseEntity.ok(armas);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Arma> obterPorId(@PathVariable Integer id) {
		validarId(id);
		Arma arma = armaService.obterPorId(id);
		return ResponseEntity.ok(arma);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Arma> alterar(@PathVariable Integer id, @Valid @RequestBody Arma arma) {
		validarId(id);
		Arma armaAlterada = armaService.alterar(id, arma);
		return ResponseEntity.ok(armaAlterada);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Integer id) {
		validarId(id);
		armaService.excluir(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/categoria/{categoria}")
	public ResponseEntity<List<Arma>> obterPorCategoria(@PathVariable String categoria) {
		List<Arma> armas = armaService.obterArmasPorCategoria(categoria);
		return ResponseEntity.ok(armas);
	}

	@GetMapping("/dano-minimo/{danoMinimo}")
	public ResponseEntity<List<Arma>> obterComDanoMinimo(@PathVariable int danoMinimo) {
		List<Arma> armas = armaService.obterArmasComDanoMinimo(danoMinimo);
		return ResponseEntity.ok(armas);
	}

	@GetMapping("/intervalo-dano")
	public ResponseEntity<List<Arma>> obterPorIntervaloDano(
			@RequestParam int danoMinimo,
			@RequestParam int danoMaximo) {
		List<Arma> armas = armaService.obterArmasPorIntervaloDano(danoMinimo, danoMaximo);
		return ResponseEntity.ok(armas);
	}

	@GetMapping("/mais-poderosas")
	public ResponseEntity<List<Arma>> obterMaisPoderosas(@RequestParam(defaultValue = "5") int limite) {
		List<Arma> armas = armaService.obterArmasMaisPoderosas(limite);
		return ResponseEntity.ok(armas);
	}

	@GetMapping("/buscar")
	public ResponseEntity<List<Arma>> buscarPorNome(@RequestParam String nome) {
		List<Arma> armas = armaService.buscarPorNome(nome);
		return ResponseEntity.ok(armas);
	}

	@GetMapping("/estatisticas/dano-medio")
	public ResponseEntity<Double> calcularDanoMedio() {
		double danoMedio = armaService.calcularDanoMedio();
		return ResponseEntity.ok(danoMedio);
	}

	@GetMapping("/mais-poderosa")
	public ResponseEntity<Arma> obterMaisPoderosa() {
		Arma arma = armaService.obterArmaMaisPoderosa();
		return ResponseEntity.ok(arma);
	}

	@GetMapping("/mais-fraca")
	public ResponseEntity<Arma> obterMaisFraca() {
		Arma arma = armaService.obterArmaMaisFraca();
		return ResponseEntity.ok(arma);
	}

	private void validarId(Integer id) {
		if (id == null || id <= 0) {
			throw new InvalidDataException("id", "deve ser um número positivo");
		}
	}
}