package br.edu.infnet.jonathanapi.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.infnet.jonathanapi.exceptions.InvalidDataException;
import br.edu.infnet.jonathanapi.exceptions.ResourceNotFoundException;
import br.edu.infnet.jonathanapi.model.domain.Inimigo;
import br.edu.infnet.jonathanapi.model.repository.InimigoRepository;

@Service
public class InimigoService {
	
	private final InimigoRepository inimigoRepository;
	
	public InimigoService(InimigoRepository inimigoRepository) {
		this.inimigoRepository = inimigoRepository;
	}
	
	public Inimigo incluir(Inimigo inimigo) {
		validarInimigo(inimigo);
		return inimigoRepository.save(inimigo);
	}
	
	public List<Inimigo> obterLista() {
		List<Inimigo> inimigos = inimigoRepository.findAll();
		if (inimigos.isEmpty()) {
			throw new ResourceNotFoundException("Nenhum inimigo cadastrado no sistema");
		}
		return inimigos;
	}
	
	public Inimigo obterPorId(Integer id) {
		return inimigoRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Inimigo", id));
	}
	
	public Inimigo alterar(Integer id, Inimigo inimigo) {
		obterPorId(id);
		validarInimigo(inimigo);
		inimigo.setId(id);
		return inimigoRepository.save(inimigo);
	}
	
	public void excluir(Integer id) {
		obterPorId(id);
		inimigoRepository.deleteById(id);
	}
	
	public List<Inimigo> obterPorNivel(int nivelMinimo, int nivelMaximo) {
		validarNiveis(nivelMinimo, nivelMaximo);
		int vidaMinima = nivelMinimo * 10;
		int vidaMaxima = nivelMaximo * 10;
		return inimigoRepository.findByVidaBetween(vidaMinima, vidaMaxima);
	}
	
	public Inimigo obterInimigoAleatorio() {
		Inimigo inimigo = inimigoRepository.findRandomInimigo();
		if (inimigo == null) {
			throw new ResourceNotFoundException("Nenhum inimigo disponível no sistema");
		}
		return inimigo;
	}
	
	private void validarInimigo(Inimigo inimigo) {
		if (inimigo == null) {
			throw new InvalidDataException("Inimigo não pode ser nulo");
		}
		if (inimigo.getNome() == null || inimigo.getNome().trim().isEmpty()) {
			throw new InvalidDataException("nome", "não pode ser vazio");
		}
		if (inimigo.getNome().length() < 3) {
			throw new InvalidDataException("nome", "deve ter no mínimo 3 caracteres");
		}
		if (inimigo.getVida() <= 0) {
			throw new InvalidDataException("vida", "deve ser maior que zero");
		}
		if (inimigo.getVida() > 999999) {
			throw new InvalidDataException("vida", "não pode ser maior que 999999");
		}
	}
	
	private void validarNiveis(int nivelMinimo, int nivelMaximo) {
		if (nivelMinimo < 1) {
			throw new InvalidDataException("nivelMinimo", "deve ser maior que 0");
		}
		if (nivelMaximo < nivelMinimo) {
			throw new InvalidDataException("nivelMaximo", "deve ser maior ou igual ao nivelMinimo");
		}
		if (nivelMaximo > 9999) {
			throw new InvalidDataException("nivelMaximo", "não pode ser maior que 9999");
		}
	}
}