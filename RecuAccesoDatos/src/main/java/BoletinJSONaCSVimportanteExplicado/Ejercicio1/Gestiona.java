package BoletinJSONaCSVimportanteExplicado.Ejercicio1;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class Gestiona { // Gestiona nunca habla con repo, siempre con servicio.
	
	public static void main(String[] args) {
		// Pasa por argumentos de Eclipse las rutas.
        String rutaJsonLibros = args[0];
        String rutaJsonAutores = args[1];
        String paisBusqueda = "Estados Unidos";
        String rutaCsv = "src/main/resources/Escritura/libros_eeuu.csv";

        Repository repositorio = new Repository();
        Service servicio = new Service(repositorio);
        Gestiona controlador = new Gestiona(servicio);

        controlador.gestionar(rutaJsonLibros, rutaJsonAutores, paisBusqueda, rutaCsv);
        
        logger.info("Mostrando lista: ");
        logger.info(servicio.listarLibrosAlmacenados());
    }
	

    private static final Logger logger = LogManager.getLogger(Gestiona.class);
    private Service servicio;

    public Gestiona(Service servicio) {
        this.servicio = servicio;
    }

    // Llama a la funcion del servicio que a su vez llama a repositorio
    public void gestionar(String rutaLibros, String rutaAutores, String paisFiltro, String rutaSalidaCsv) {
        logger.info("Iniciando carga y validación de libros desde ambos ficheros JSON");
        // Pasa por parametros lo necesario.
        servicio.procesarYAlmacenarLibros(rutaLibros, rutaAutores);

        logger.info("Exportando libros del país '{}' a CSV", paisFiltro);
        // Llama para escribir el csv.
        boolean exitoCsv = servicio.exportarLibrosPorPaisCSV(paisFiltro, rutaSalidaCsv);
        if (exitoCsv) {
            logger.info("Fichero CSV generado correctamente en: {}", rutaSalidaCsv);
        } else {
            logger.error("No se pudo generar el fichero CSV.");
        }

        System.out.println("Listado final de libros almacenados en la BD simulada");
        // Mete en una lista todos los libros validos.
        List<Libro> librosValidos = servicio.listarLibrosAlmacenados();

        for (Libro l : librosValidos) {
            String autorNombre;
            Autor autorLibro = l.getAutor();

            if (autorLibro != null) {
                autorNombre = autorLibro.getNombre();
            } else {
                autorNombre = "Sin autor asignado";
            }

            logger.info("{} | Editorial: {} | Autor: {}", l.getTitulo(), l.getEditorial(), autorNombre);
        }
    }
}
