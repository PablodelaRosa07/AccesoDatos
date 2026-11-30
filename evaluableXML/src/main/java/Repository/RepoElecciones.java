package Repository;

import java.util.ArrayList;
import java.util.List;

import Models.Sindicato;
import Models.VotosSindicato;
import Service.EleccionesFunciones;


public class RepoElecciones {
	
	private final EleccionesFunciones eleccionesFunciones;
	private List<VotosSindicato> listaVotos;
	
	
	public RepoElecciones() {
		super();
		this.eleccionesFunciones = new EleccionesFunciones();
		this.listaVotos = new ArrayList<VotosSindicato>();
	}


	public RepoElecciones(String rutaFichero) throws Exception {
		super();
		this.eleccionesFunciones = new EleccionesFunciones();
		this.listaVotos = new ArrayList<VotosSindicato>();
		cargarDesdeFichero(rutaFichero);   // Para que cargue el fichero nada más se cree el repositorio
	}

	
	public void cargarDesdeFichero(String rutaFichero) throws Exception {
		if (rutaFichero != null && !rutaFichero.trim().isEmpty()) {
			this.listaVotos = this.eleccionesFunciones.leerTodosRecuentosVotos(rutaFichero);
		}
	}

	public boolean guardarEnFichero(List<VotosSindicato> listaVotos, String rutaFichero, Sindicato sindicato, int numVotos, String colegioElectoral) {
		return this.eleccionesFunciones.registrarRecuentoVotos(listaVotos, rutaFichero, sindicato, numVotos, colegioElectoral);
	}


	public List<VotosSindicato> getListaVotos() {
		return this.listaVotos;
	}

	public void setListaMascotas(List<VotosSindicato> listaMascotas) {
		this.listaVotos = listaMascotas;
	}
	
	
	
	
	
}
