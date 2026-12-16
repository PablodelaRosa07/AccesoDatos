package BoletinJSONaCSVimportanteExplicado.Ejercicio1;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class Service {
    private static final Logger logger = LogManager.getLogger(Service.class);
    private Repository repositorio;

    public Service(Repository repositorio) {
        this.repositorio = repositorio;
    }

    
    public void procesarYAlmacenarLibros(String rutaLibros, String rutaAutores) {
    	// Guarda en una lista los libros gaurdados
        List<Libro> librosCargados = repositorio.leerFicherosJson(rutaLibros, rutaAutores);

        for (Libro libro : librosCargados) {
        	// Valida si el libro es correcto (con la función de abajo)
            if (validarLibro(libro)) {
            	// Si es correcto se guarda (llamando a la funcion guardar para que guarde en listaTodo)
                repositorio.guardar(libro);
                logger.info("Libro dado de alta exitosamente: '{}' (ISBN: {})", libro.getTitulo(), libro.getIsbn());
            } else {
                String tituloStr;
                // Si el libro existe y el titulo no es nulo:
                if (libro != null && libro.getTitulo() != null) {
                	// No se valida el libro y se obtiene el titulo para mostrar el error.
                    tituloStr = libro.getTitulo();
                } else {
                    tituloStr = "Título desconocido";
                }
                logger.error("No se ha podido realizar el alta del libro '{}' por no tener información de la editorial o datos obligatorios.", tituloStr);
            }
        }
    }

    // Agrega un nuevo libro pasandolo por parametro
    public boolean agregarNuevoLibro(Libro libro) {
        boolean exito = false;

        // Comprueba si el libro es válido. Mismo procedimiento de antes.
        if (validarLibro(libro)) {
            repositorio.guardar(libro);
            logger.info("Nuevo libro añadido manualmente con éxito: '{}'", libro.getTitulo());
            exito = true;
        } else {
            String tituloStr;
            if (libro != null && libro.getTitulo() != null) {
                tituloStr = libro.getTitulo();
            } else {
                tituloStr = "Título desconocido";
            }
            logger.error("Fallo al añadir el nuevo libro '{}'. Faltan datos obligatorios.", tituloStr);
        }

        return exito; // Único return
    }

    // Le pasa el isbn por parametro para eliminar.
    public boolean eliminarLibro(String isbn) {
        boolean resultadoBaja = false;
        // Llama a la funcion del repo para eliminar por isbn (devuelve true or false).
        boolean exitoRepositorio = repositorio.eliminarPorIsbn(isbn);

        // Si es true:
        if (exitoRepositorio) {
            logger.info("Libro con ISBN '{}' dado de baja correctamente.", isbn);
            resultadoBaja = true;
        } else {
            logger.error("No se ha podido realizar la baja. El ISBN '{}' no existe en el sistema.", isbn);
        }

        return resultadoBaja; // Único return
    }

    // Escribe un csv filtrado por pais.
    public boolean exportarLibrosPorPaisCSV(String pais, String rutaDestino) {
        boolean exportado = false;
        // Llama a la funcion obtener por pais y lo guarda en una lista que ya viene filtrada
        List<Libro> librosFiltrados = repositorio.obtenerPorPais(pais);

        // Intenta pintar en la ruta de destino
        try (PrintWriter writer = new PrintWriter(new FileWriter(rutaDestino))) {
        	// Escribe la cabecera
            writer.println("isbn,titulo,nombre_autor,apellidos_autor,pais_autor");

            // Recorre la lista filtrada y obtiene todos los atributos
            for (Libro libro : librosFiltrados) {
                Autor autor = libro.getAutor();
                
                String nombreAutor;
                if (autor != null && autor.getNombre() != null) {
                    nombreAutor = autor.getNombre();
                } else {
                    nombreAutor = "";
                }

                String apellidosAutor;
                if (autor != null && autor.getApellidos() != null) {
                    apellidosAutor = autor.getApellidos();
                } else {
                    apellidosAutor = "";
                }

                String paisAutor;
                if (autor != null && autor.getPais() != null) {
                    paisAutor = autor.getPais();
                } else {
                    paisAutor = "";
                }
                
                // Escribe todos los atributos por linea
                writer.println(libro.getIsbn() + "," + libro.getTitulo() + "," + nombreAutor + "," + apellidosAutor + "," + paisAutor);
            }

            logger.info("Exportación completada exitosamente. Se han guardado {} libros del país '{}' en '{}'.", librosFiltrados.size(), pais, rutaDestino);
            exportado = true;
        } catch (IOException e) {
            logger.error("Error al generar el fichero CSV para el país '{}': {}", pais, e.getMessage());
        }

        return exportado; // Único return
    }

    
    // Si devuelve true: se valida, si no: no.
    private boolean validarLibro(Libro libro) {
        boolean valido = true;

        // Valida que exista y no sea nulo. 
        if (libro == null) {
            valido = false;
        } else if (libro.getIsbn() == null || libro.getIsbn().trim().isEmpty()) {
            valido = false;
        } else if (libro.getTitulo() == null || libro.getTitulo().trim().isEmpty()) {
            valido = false;
        } else if (libro.getEditorial() == null || libro.getEditorial().trim().isEmpty()) {
            valido = false;
        }

        return valido; // Único return
    }

    // Llama a la funcion del repositorio para mostrar todos los libros validados
    public List<Libro> listarLibrosAlmacenados() {
        List<Libro> listaLibros = repositorio.obtenerTodos();
        return listaLibros; // Único return
    }
}