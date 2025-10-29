package br.edu.infnet.jonathanapi.model.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "jogador")
public class Jogador extends Personagem {
	
	@Column(nullable = false)
	private int nivel;
	
	@Column(name = "pocoes_restantes", nullable = false)
	private int poçõesRestantes = 3;
	
	@Column(nullable = false)
	private int mana = 100;
	
	@Column(name = "mana_maxima", nullable = false)
	private int manaMaxima;
	
	@Column(name = "vida_maxima", nullable = false)
	private int vidaMaxima;
	
	public Jogador() {
		super();
	}
	
	public int getMana() {
		return mana;
	}
	
	public int getVidaMaxima() {
		return vidaMaxima;
	}
	
	public void setMana(int mana) {
		this.mana = Math.min(mana, manaMaxima);
	}
	
	public int getManaMaxima() {
		return manaMaxima;
	}
	
	public void setManaMaxima(int manaMaxima) {
		this.manaMaxima = manaMaxima;
	}
	
	public void setVidaMaxima(int vidaMaxima) {
		this.vidaMaxima = vidaMaxima;
	}
	
	public int getPoçõesRestantes() {
		return poçõesRestantes;
	}
	
	public void setPoçõesRestantes(int poçõesRestantes) {
		this.poçõesRestantes = poçõesRestantes;
	}
	
	public int getNivel() {
		return nivel;
	}
	
	public void setNivel(int nivel) {
		this.nivel = nivel;
	}
	
	public void recuperarMana(int quantidade) {
		this.mana = Math.min(this.mana + quantidade, manaMaxima);
		exibirMensagemRecuperacaoMana(quantidade);
	}
	
	private void exibirMensagemRecuperacaoMana(int quantidade) {
		System.out.printf("\nVocê recuperou %d de mana. Mana atual: %d%n", quantidade, this.mana);
	}
	
	public void regenerarManaPassivamente() {
		int regeneracao = 5;
		this.mana = Math.min(this.mana + regeneracao, manaMaxima);
		System.out.printf("\nVocê regenerou %d pontos de mana. Mana atual: %d%n", regeneracao, this.mana);
	}
	
	private void mostrarManaAtual() {
		System.out.printf("\nMana atual: %d%n", this.mana);
	}
}