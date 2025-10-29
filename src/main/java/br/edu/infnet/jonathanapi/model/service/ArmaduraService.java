package br.edu.infnet.jonathanapi.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.infnet.jonathanapi.exceptions.InvalidDataException;
import br.edu.infnet.jonathanapi.exceptions.ResourceNotFoundException;
import br.edu.infnet.jonathanapi.model.domain.Armadura;
import br.edu.infnet.jonathanapi.model.repository.ArmaduraRepository;

@Service
public class ArmaduraService {
	
	private final ArmaduraRepository armaduraRepository;
	
	public ArmaduraService(ArmaduraRepository armaduraRepository) {
		this.armaduraRepository = armaduraRepository;
	}
	
	public Armadura incluir(Armadura armadura) {
		validarArmadura(armadura);
		return armaduraRepository.save(armadura);
	}
	
	public List<Armadura> obterLista() {
		List<Armadura> armaduras = armaduraRepository.findAll();
		if (armaduras.isEmpty()) {
			throw new ResourceNotFoundException("Nenhuma armadura cadastrada no sistema");
		}
		return armaduras;
	}
	
	public Armadura obterPorId(Integer id) {
		return armaduraRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Armadura", id));
	}
	
	public Armadura alterar(Integer id, Armadura armadura) {
		obterPorId(id);
		validarArmadura(armadura);
		armadura.setId(id);
		return armaduraRepository.save(armadura);
	}
	
	public void excluir(Integer id) {
		obterPorId(id);
		armaduraRepository.deleteById(id);
	}
	
	private void validarArmadura(Armadura armadura) {
		if (armadura == null) {
			throw new InvalidDataException("Armadura não pode ser nula");
		}
		if (armadura.getNome() == null || armadura.getNome().trim().isEmpty()) {
			throw new InvalidDataException("nome", "não pode ser vazio");
		}
		if (armadura.getNome().length() < 3) {
			throw new InvalidDataException("nome", "deve ter no mínimo 3 caracteres");
		}
		if (armadura.getDefesa() < 0) {
			throw new InvalidDataException("defesa", "não pode ser negativo");
		}
		if (armadura.getDefesa() > 9999) {
			throw new InvalidDataException("defesa", "não pode ser maior que 9999");
		}
	}
}