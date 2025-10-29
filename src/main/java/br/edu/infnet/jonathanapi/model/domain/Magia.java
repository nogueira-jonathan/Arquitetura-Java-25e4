package br.edu.infnet.jonathanapi.model.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "magia")
public class Magia {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable = false, length = 100)
	private String nome;
	
	@Column(nullable = false)
	private int dano;
	
	@Column(nullable = false, length = 1)
	private String rank;
	
	@Column(name = "custo_mana", nullable = false)
	private int custoMana;
	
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
	
	@Override
	public String toString() {
		return "Magia [id=" + id + ", nome=" + nome + ", dano=" + dano +
				", rank=" + rank + ", custoMana=" + custoMana + "]";
	}
}