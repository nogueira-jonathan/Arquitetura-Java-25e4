package br.edu.infnet.jonathanapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
	public ResponseEntity<Armadura> incluir(@RequestBody Armadura armadura) {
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
	public ResponseEntity<Armadura> alterar(@PathVariable Integer id, @RequestBody Armadura armadura) {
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

	private void validarId(Integer id) {
		if (id == null || id <= 0) {
			throw new InvalidDataException("id", "deve ser um número positivo");
		}
	}
}