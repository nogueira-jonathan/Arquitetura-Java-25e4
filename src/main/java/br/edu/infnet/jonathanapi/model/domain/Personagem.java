package br.edu.infnet.jonathanapi.model.domain;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public class Personagem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank(message = "Nome é obrigatório")
	@Size(max = 100, message = "Nome deve ter no máximo 100 caracteres")
	@Column(nullable = false, length = 100)
	private String nome;

	@Min(value = 1, message = "Vida deve ser no mínimo 1")
	@Column(nullable = false)
	private int vida;

	@Min(value = 1, message = "Força deve ser no mínimo 1")
	@Max(value = 100, message = "Força deve ser no máximo 100")
	@Column(nullable = false)
	private int forca;

	@Min(value = 1, message = "Constituição deve ser no mínimo 1")
	@Max(value = 100, message = "Constituição deve ser no máximo 100")
	@Column(nullable = false)
	private int constituicao;

	@Min(value = 1, message = "Agilidade deve ser no mínimo 1")
	@Max(value = 100, message = "Agilidade deve ser no máximo 100")
	@Column(nullable = false)
	private int agilidade;

	@Min(value = 1, message = "Destreza deve ser no mínimo 1")
	@Max(value = 100, message = "Destreza deve ser no máximo 100")
	@Column(nullable = false)
	private int destreza;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "arma_id")
	private Arma arma;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "armadura_id")
	private Armadura armadura;

	public Personagem() {
	}

	@Override
	public String toString() {
		return "Personagem [id=" + id +
				", nome=" + nome +
				", vida=" + vida +
				", forca=" + forca +
				", constituicao=" + constituicao +
				", agilidade=" + agilidade +
				", destreza=" + destreza + "]";
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public int getVida() {
		return vida;
	}

	public void setVida(int vida) {
		this.vida = vida;
	}

	public int getForca() {
		return forca;
	}

	public void setForca(int forca) {
		this.forca = forca;
	}

	public int getConstituicao() {
		return constituicao;
	}

	public void setConstituicao(int constituicao) {
		this.constituicao = constituicao;
	}

	public int getAgilidade() {
		return agilidade;
	}

	public void setAgilidade(int agilidade) {
		this.agilidade = agilidade;
	}

	public int getDestreza() {
		return destreza;
	}

	public void setDestreza(int destreza) {
		this.destreza = destreza;
	}

	public Arma getArma() {
		return arma;
	}

	public void equiparArma(Arma arma) {
		this.arma = arma;
	}

	public Armadura getArmadura() {
		return armadura;
	}

	public void equiparArmadura(Armadura armadura) {
		this.armadura = armadura;
	}
}