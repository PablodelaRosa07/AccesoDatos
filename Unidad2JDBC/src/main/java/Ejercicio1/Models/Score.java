package Ejercicio1.Models;

import java.util.Objects;

public class Score {

	private int id;
	private	Tipo tipo;
	private double puntuacion;
	private int estudiante_id;
	private Estudiante estudiante;
	
	public Score(int id, Tipo tipo, double puntuacion, int estudiante_id, Estudiante estudiante) throws Exception {
		super();
		this.id = id;
		
		if (tipo != null) {
			this.tipo = tipo;
		}
		else {
			throw new Exception("No se ha podido construir la direccion");
		}
		
		if (estudiante != null) {
			this.estudiante = estudiante;
		}
		else {
			throw new Exception("No se ha podido construir la direccion");
		}
		
		if (puntuacion <= 10 && puntuacion >= 0) {
			this.puntuacion = puntuacion;
		}
		else {
			throw new Exception("No se ha podido construir la direccion");
		}
		
		this.estudiante_id = estudiante_id;
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Tipo getTipo() {
		return tipo;
	}

	public void setTipo(Tipo tipo) {
		this.tipo = tipo;
	}

	public double getPuntuacion() {
		return puntuacion;
	}

	public void setPuntuacion(double puntuacion) {
		this.puntuacion = puntuacion;
	}

	public int getEstudiante_id() {
		return estudiante_id;
	}

	public void setEstudiante_id(int estudiante_id) {
		this.estudiante_id = estudiante_id;
	}

	public Estudiante getEstudiante() {
		return estudiante;
	}

	public void setEstudiante(Estudiante estudiante) {
		this.estudiante = estudiante;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Score other = (Score) obj;
		return id == other.id;
	}

	@Override
	public String toString() {
		return "Score [id=" + id + ", tipo=" + tipo + ", puntuacion=" + puntuacion + ", estudiante_id=" + estudiante_id
				+ ", estudiante=" + estudiante + "]";
	}
	
	
}
