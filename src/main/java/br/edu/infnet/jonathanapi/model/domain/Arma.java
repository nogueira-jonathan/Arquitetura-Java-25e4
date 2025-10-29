package br.edu.infnet.jonathanapi.model.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "arma")
public class Arma {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable = false, length = 100)
	private String nome;
	
	@Column(nullable = false)
	private int dano;
	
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