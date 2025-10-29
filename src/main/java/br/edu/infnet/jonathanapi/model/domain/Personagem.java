package br.edu.infnet.jonathanapi.model.domain;

import jakarta.persistence.*;

@MappedSuperclass
public class Personagem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable = false, length = 100)
	private String nome;
	
	@Column(nullable = false)
	private int vida;
	
	@Column(nullable = false)
	private int forca;
	
	@Column(nullable = false)
	private int constituicao;
	
	@Column(nullable = false)
	private int agilidade;
	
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