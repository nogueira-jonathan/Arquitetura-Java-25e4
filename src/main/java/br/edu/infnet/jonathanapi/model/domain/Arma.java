package br.edu.infnet.jonathanapi.model.domain;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "arma", uniqueConstraints = {
    @UniqueConstraint(name = "uk_arma_nome", columnNames = "nome")
})
public class Arma {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank(message = "Nome da arma é obrigatório")
	@Size(max = 100, message = "Nome deve ter no máximo 100 caracteres")
	@Column(nullable = false, length = 100, unique = true)
	private String nome;

	@Min(value = 1, message = "Dano deve ser no mínimo 1")
	@Max(value = 9999, message = "Dano deve ser no máximo 9999")
	@Column(nullable = false)
	private int dano;

	@Pattern(regexp = "^(LEVE|MEDIA|PESADA)$", message = "Categoria deve ser LEVE, MEDIA ou PESADA")
	@Size(max = 50, message = "Categoria deve ter no máximo 50 caracteres")
	@Column(length = 50)
	private String categoria;

	public Arma() {
	}

	public Arma(String nome, int dano, String categoria) {
		this.nome = nome;
		this.dano = dano;
		this.categoria = categoria;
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

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	@Override
	public String toString() {
		return "Arma [id=" + id + ", nome=" + nome + ", dano=" + dano +
				", categoria=" + categoria + "]";
	}
}