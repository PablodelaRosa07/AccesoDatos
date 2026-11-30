package Service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import Models.Sindicato;
import Models.VotosSindicato;
import Repository.RepoElecciones;

public class ServicioElecciones {
	
	private static final Logger logger = LogManager.getLogger(ServicioElecciones.class);
	private final RepoElecciones repoElecciones;
	
	public ServicioElecciones() {
		this.repoElecciones = new RepoElecciones();
	}
	
	public ServicioElecciones(RepoElecciones repositorioMascotas) {
		super();
		this.repoElecciones = new RepoElecciones();
	}
	
	
	
	
	
	public List<VotosSindicato> cargarDesdeFicheroXML(String rutaFichero) throws Exception  {
		repoElecciones.cargarDesdeFichero(rutaFichero);
		return repoElecciones.getListaVotos();
	}

	public boolean guardarVoto(List<VotosSindicato> listaVotos, String rutaFichero, Sindicato sindicato, int numVotos, String colegioElectoral) {
		return repoElecciones.guardarEnFichero(listaVotos, rutaFichero, sindicato, numVotos, colegioElectoral);
	}



	public List<VotosSindicato> listarVotos() {
		return repoElecciones.getListaVotos();
	}
	
	

}
