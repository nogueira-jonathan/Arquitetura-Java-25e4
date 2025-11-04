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
import br.edu.infnet.jonathanapi.model.domain.Magia;
import br.edu.infnet.jonathanapi.model.service.MagiaService;

@RestController
@RequestMapping("/api/magias")
public class MagiaController {

	private final MagiaService magiaService;

	public MagiaController(MagiaService magiaService) {
		this.magiaService = magiaService;
	}

	@PostMapping
	public ResponseEntity<Magia> incluir(@Valid @RequestBody Magia magia) {
		Magia magiaIncluida = magiaService.incluir(magia);
		return ResponseEntity.status(HttpStatus.CREATED).body(magiaIncluida);
	}

	@GetMapping
	public ResponseEntity<List<Magia>> obterLista() {
		List<Magia> magias = magiaService.obterLista();
		return ResponseEntity.ok(magias);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Magia> obterPorId(@PathVariable Integer id) {
		validarId(id);
		Magia magia = magiaService.obterPorId(id);
		return ResponseEntity.ok(magia);
	}

	@GetMapping("/rank/{rank}")
	public ResponseEntity<List<Magia>> obterPorRank(@PathVariable String rank) {
		List<Magia> magias = magiaService.obterPorRank(rank);
		return ResponseEntity.ok(magias);
	}

	@GetMapping("/custo")
	public ResponseEntity<List<Magia>> obterPorCustoMaximo(@RequestParam int custoMaximo) {
		List<Magia> magias = magiaService.obterPorCustoMaximo(custoMaximo);
		return ResponseEntity.ok(magias);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Magia> alterar(@PathVariable Integer id, @Valid @RequestBody Magia magia) {
		validarId(id);
		Magia magiaAlterada = magiaService.alterar(id, magia);
		return ResponseEntity.ok(magiaAlterada);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Integer id) {
		validarId(id);
		magiaService.excluir(id);
		return ResponseEntity.noContent().build();
	}

	private void validarId(Integer id) {
		if (id == null || id <= 0) {
			throw new InvalidDataException("id", "deve ser um número positivo");
		}
	}
}