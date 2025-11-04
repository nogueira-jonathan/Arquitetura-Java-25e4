package br.edu.infnet.jonathanapi.model.domain;

import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "inimigo")
public class Inimigo extends Personagem {

	@Size(max = 50, message = "Tipo deve ter no máximo 50 caracteres")
	@Column(length = 50)
	private String tipo;

	@Min(value = 0, message = "Recompensa de experiência deve ser no mínimo 0")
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