package br.edu.infnet.jonathanapi.model.domain;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "magia")
public class Magia {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank(message = "Nome da magia é obrigatório")
	@Size(max = 100, message = "Nome deve ter no máximo 100 caracteres")
	@Column(nullable = false, length = 100)
	private String nome;

	@Min(value = 1, message = "Dano deve ser no mínimo 1")
	@Max(value = 9999, message = "Dano deve ser no máximo 9999")
	@Column(nullable = false)
	private int dano;

	@NotBlank(message = "Rank é obrigatório")
	@Pattern(regexp = "^[SABCDEF]$", message = "Rank deve ser S, A, B, C, D, E ou F")
	@Column(nullable = false, length = 1)
	private String rank;

	@Min(value = 0, message = "Custo de mana deve ser no mínimo 0")
	@Max(value = 100, message = "Custo de mana deve ser no máximo 100")
	@Column(name = "custo_mana", nullable = false)
	private int custoMana;

	@ManyToOne
	@JoinColumn(name = "jogador_id")
	@JsonIgnore
	private Jogador jogador;

	public Magia() {
	}

	public Magia(String nome, int dano, String rank, int custoMana) {
		this.nome = nome;
		this.dano = dano;
		this.rank = rank;
		this.custoMana = custoMana;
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

	public int getDano() {
		return dano;
	}

	public void setDano(int dano) {
		this.dano = dano;
	}

	public String getRank() {
		return rank;
	}

	public void setRank(String rank) {
		this.rank = rank;
	}

	public int getCustoMana() {
		return custoMana;
	}

	public void setCustoMana(int custoMana) {
		this.custoMana = custoMana;
	}

	public Jogador getJogador() {
		return jogador;
	}

	public void setJogador(Jogador jogador) {
		this.jogador = jogador;
	}

	@Override
	public String toString() {
		return "Magia [id=" + id + ", nome=" + nome + ", dano=" + dano +
				", rank=" + rank + ", custoMana=" + custoMana + "]";
	}
}