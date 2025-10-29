package br.edu.infnet.jonathanapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
	public ResponseEntity<Arma> incluir(@RequestBody Arma arma) {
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
	public ResponseEntity<Arma> alterar(@PathVariable Integer id, @RequestBody Arma arma) {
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

	private void validarId(Integer id) {
		if (id == null || id <= 0) {
			throw new InvalidDataException("id", "deve ser um número positivo");
		}
	}
}