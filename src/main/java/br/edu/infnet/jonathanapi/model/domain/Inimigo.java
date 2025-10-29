package br.edu.infnet.jonathanapi.model.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "inimigo")
public class Inimigo extends Personagem {
	
	@Column(length = 50)
	private String tipo;
	
	@Column(name = "recompensa_experiencia")
	private int recompensaExperiencia;
	
	public Inimigo() {
		super();
	}
	
	public String getTipo() {
		return tipo;
	}
	
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public int getRecompensaExperiencia() {
		return recompensaExperiencia;
	}
	
	public void setRecompensaExperiencia(int recompensaExperiencia) {
		this.recompensaExperiencia = recompensaExperiencia;
	}
	
	@Override
	public String toString() {
		return "Inimigo [id=" + getId() +
				", nome=" + getNome() +
				", vida=" + getVida() +
				", forca=" + getForca() +
				", constituicao=" + getConstituicao() +
				", agilidade=" + getAgilidade() +
				", destreza=" + getDestreza() +
				", tipo=" + tipo +
				", recompensaExperiencia=" + recompensaExperiencia + "]";
	}
}