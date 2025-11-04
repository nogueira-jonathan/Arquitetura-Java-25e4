package br.edu.infnet.jonathanapi.model.domain;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "armadura")
public class Armadura {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank(message = "Nome da armadura é obrigatório")
	@Size(max = 100, message = "Nome deve ter no máximo 100 caracteres")
	@Column(nullable = false, length = 100)
	private String nome;

	@Min(value = 1, message = "Defesa deve ser no mínimo 1")
	@Max(value = 9999, message = "Defesa deve ser no máximo 9999")
	@Column(nullable = false)
	private int defesa;

	public Armadura() {
	}

	public Armadura(String nome, int defesa) {
		this.nome = nome;
		this.defesa = defesa;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getDefesa() {
		return defesa;
	}

	public void setDefesa(int defesa) {
		this.defesa = defesa;
	}

	@Override
	public String toString() {
		return "Armadura [id=" + id + ", nome=" + nome + ", defesa=" + defesa + "]";
	}
}