package br.edu.infnet.jonathanapi.model.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "armadura")
public class Armadura {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable = false, length = 100)
	private String nome;
	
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