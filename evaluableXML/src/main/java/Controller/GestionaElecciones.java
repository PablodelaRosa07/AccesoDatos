package Controller;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import Models.Sindicato;
import Models.VotosSindicato;
import Service.ServicioElecciones;


public class GestionaElecciones {

	private static final Logger logger = LogManager.getLogger(GestionaElecciones.class);

	public static void main(String[] args) throws Exception {
		ServicioElecciones servicio = new ServicioElecciones();
		List<VotosSindicato> votosSindicatosLista = servicio.cargarDesdeFicheroXML("votos.xml");
		servicio.guardarVoto(votosSindicatosLista,"votos.xml", Sindicato.UGT, 38, "SE-001");

		logger.info("Total de recuentos cargados: " + votosSindicatosLista.size());
		logger.info(votosSindicatosLista);
	}
}
