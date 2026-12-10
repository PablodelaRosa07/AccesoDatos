package Ejercicio1.Models;

import java.util.Objects;

public class Direccion {

	private int id;
	private String calle;
	private String ciudad;
	private String codigo_postal;
	private int estudiante_id;
	private String direccion_estudiante;
	private Estudiante estudiante;
	
	public Direccion(int id, String calle, String ciudad, String codigo_postal, int estudiante_id,
			String direccion_estudiante, Estudiante estudiante) throws Exception {
		super();
		this.id = id;
		
		if (calle != null) {
			this.calle = calle;
		}
		else {
			throw new Exception("No se ha podido construir la direccion");
		}
		
		if (ciudad != null) {
			this.ciudad = ciudad;
		}
		else {
			throw new Exception("No se ha podido construir la direccion");
		}
		
		if (codigo_postal != null) {
			this.codigo_postal = codigo_postal;
		}
		else {
			throw new Exception("No se ha podido construir la direccion");
		}
		
		this.estudiante_id = estudiante_id;
		this.direccion_estudiante = direccion_estudiante;
		this.estudiante = estudiante;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getCodigo_postal() {
		return codigo_postal;
	}

	public void setCodigo_postal(String codigo_postal) {
		this.codigo_postal = codigo_postal;
	}

	public int getEstudiante_id() {
		return estudiante_id;
	}

	public void setEstudiante_id(int estudiante_id) {
		this.estudiante_id = estudiante_id;
	}

	public String getDireccion_estudiante() {
		return direccion_estudiante;
	}

	public void setDireccion_estudiante(String direccion_estudiante) {
		this.direccion_estudiante = direccion_estudiante;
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
		Direccion other = (Direccion) obj;
		return id == other.id;
	}

	@Override
	public String toString() {
		return "Direccion [id=" + id + ", calle=" + calle + ", ciudad=" + ciudad + ", codigo_postal=" + codigo_postal
				+ ", estudiante_id=" + estudiante_id + ", direccion_estudiante=" + direccion_estudiante
				+ ", estudiante=" + estudiante + "]";
	}
	
	
	
}
