package Ejercicio1.Models;

import java.util.Objects;

public class Estudiante {

	private int id;
	private String nombre;
	private int edad;
	private String email;
	private double nota_media;
	
	public Estudiante(int id, String nombre, int edad, String email, double nota_media) throws Exception {
		super();
		this.id = id;
		
		if (nombre != null && email != null) {
			this.nombre = nombre;
			this.email = email;			
		}
		else {
			throw new Exception("No se ha podido construir el estudiante");
		}
		
		if (edad >= 0) {
			this.edad = edad;
		}
		else {
			throw new Exception("No se ha podido construir el estudiante");
		}
		
		if (nota_media <= 10 && nota_media >= 0) {
			this.nota_media = nota_media;
		}
		else {
			throw new Exception("No se ha podido construir el estudiante");
		}
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public double getNota_media() {
		return nota_media;
	}

	public void setNota_media(double nota_media) {
		this.nota_media = nota_media;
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
		Estudiante other = (Estudiante) obj;
		return id == other.id;
	}

	@Override
	public String toString() {
		return "Estudiante [id=" + id + ", nombre=" + nombre + ", edad=" + edad + ", email=" + email + ", nota_media="
				+ nota_media + "]";
	}
	
	
	
	
}
