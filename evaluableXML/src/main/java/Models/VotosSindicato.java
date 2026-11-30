package Models;

import java.util.Objects;

import Exception.EleccionesException;

public class VotosSindicato {
	
	private ColegioElectoral colegioElectoral;
	private Sindicato sindicato;
	private int numVotos;
	
	
	public VotosSindicato(ColegioElectoral colegioElectoral, Sindicato sindicato, int numVotos) throws Exception {
		super();
		this.colegioElectoral = colegioElectoral;
		this.sindicato = sindicato;
		
		if (numVotos < 0) {
			throw new EleccionesException("Los votos no pueden ser negativos");
		}
		else {
			this.numVotos = numVotos;
		}
		
	}


	public ColegioElectoral getColegioElectoral() {
		return colegioElectoral;
	}


	public void setColegioElectoral(ColegioElectoral colegioElectoral) {
		this.colegioElectoral = colegioElectoral;
	}


	public Sindicato getSindicato() {
		return sindicato;
	}


	public void setSindicato(Sindicato sindicato) {
		this.sindicato = sindicato;
	}


	public int getNumVotos() {
		return numVotos;
	}


	public void setNumVotos(int numVotos) {
		this.numVotos = numVotos;
	}


	@Override
	public int hashCode() {
		return Objects.hash(colegioElectoral, sindicato);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		VotosSindicato other = (VotosSindicato) obj;
		return Objects.equals(colegioElectoral, other.colegioElectoral) && sindicato == other.sindicato;
	}


	@Override
	public String toString() {
		return "VotosSindicato [sindicato=" + sindicato + ", numVotos=" + numVotos + "]";
	}


	


	
	
	
	
	
	
}
