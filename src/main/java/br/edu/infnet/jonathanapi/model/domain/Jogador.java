package br.edu.infnet.jonathanapi.model.domain;

import java.util.ArrayList;
import java.util.List;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "jogador")
public class Jogador extends Personagem {

	@Min(value = 1, message = "Nível deve ser no mínimo 1")
	@Max(value = 100, message = "Nível deve ser no máximo 100")
	@Column(nullable = false)
	private int nivel;

	@Min(value = 0, message = "Poções restantes deve ser no mínimo 0")
	@Column(name = "pocoes_restantes", nullable = false)
	private int poçõesRestantes = 3;

	@Min(value = 0, message = "Mana deve ser no mínimo 0")
	@Column(nullable = false)
	private int mana = 100;

	@Min(value = 0, message = "Mana máxima deve ser no mínimo 0")
	@Column(name = "mana_maxima", nullable = false)
	private int manaMaxima;

	@Min(value = 1, message = "Vida máxima deve ser no mínimo 1")
	@Column(name = "vida_maxima", nullable = false)
	private int vidaMaxima;

	@OneToMany(mappedBy = "jogador", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Magia> magias = new ArrayList<>();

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

	public List<Magia> getMagias() {
		return magias;
	}

	public void setMagias(List<Magia> magias) {
		this.magias = magias;
	}

	public void aprenderMagia(Magia magia) {
		magias.add(magia);
		magia.setJogador(this);
	}

	public void esquecerMagia(Magia magia) {
		magias.remove(magia);
		magia.setJogador(null);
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