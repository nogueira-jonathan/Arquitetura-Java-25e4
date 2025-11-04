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
import br.edu.infnet.jonathanapi.model.domain.Inimigo;
import br.edu.infnet.jonathanapi.model.service.InimigoService;

@RestController
@RequestMapping("/api/inimigos")
public class InimigoController {

	private final InimigoService inimigoService;

	public InimigoController(InimigoService inimigoService) {
		this.inimigoService = inimigoService;
	}

	@PostMapping
	public ResponseEntity<Inimigo> incluir(@Valid @RequestBody Inimigo inimigo) {
		Inimigo inimigoIncluido = inimigoService.incluir(inimigo);
		return ResponseEntity.status(HttpStatus.CREATED).body(inimigoIncluido);
	}

	@GetMapping
	public ResponseEntity<List<Inimigo>> obterLista() {
		List<Inimigo> inimigos = inimigoService.obterLista();
		return ResponseEntity.ok(inimigos);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Inimigo> obterPorId(@PathVariable Integer id) {
		validarId(id);
		Inimigo inimigo = inimigoService.obterPorId(id);
		return ResponseEntity.ok(inimigo);
	}

	@GetMapping("/aleatorio")
	public ResponseEntity<Inimigo> obterInimigoAleatorio() {
		Inimigo inimigo = inimigoService.obterInimigoAleatorio();
		return ResponseEntity.ok(inimigo);
	}

	@GetMapping("/nivel")
	public ResponseEntity<List<Inimigo>> obterPorNivel(
			@RequestParam int nivelMinimo, 
			@RequestParam int nivelMaximo) {
		List<Inimigo> inimigos = inimigoService.obterPorNivel(nivelMinimo, nivelMaximo);
		return ResponseEntity.ok(inimigos);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Inimigo> alterar(@PathVariable Integer id, @Valid @RequestBody Inimigo inimigo) {
		validarId(id);
		Inimigo inimigoAlterado = inimigoService.alterar(id, inimigo);
		return ResponseEntity.ok(inimigoAlterado);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Integer id) {
		validarId(id);
		inimigoService.excluir(id);
		return ResponseEntity.noContent().build();
	}

	private void validarId(Integer id) {
		if (id == null || id <= 0) {
			throw new InvalidDataException("id", "deve ser um número positivo");
		}
	}
}