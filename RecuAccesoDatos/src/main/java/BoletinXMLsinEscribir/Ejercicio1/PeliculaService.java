package BoletinXMLsinEscribir.Ejercicio1;

import java.util.List;


public class PeliculaService {

    private PeliculaRepositorio peliculaRepositorio;

    public PeliculaService() {
        this.peliculaRepositorio = new PeliculaRepositorio();
    }

    public PeliculaService(PeliculaRepositorio peliculaRepositorio) {
        if (peliculaRepositorio != null) {
            this.peliculaRepositorio = peliculaRepositorio;
        } else {
            this.peliculaRepositorio = new PeliculaRepositorio();
        }
    }

    // Llama a la funcion del repositorio pasandole el fichero comom argumento, carga una lista de películas desde un archivo
    public void cargarPeliculasDesdeFichero(String nombreFichero) {
        peliculaRepositorio.cargarDesdeXML(nombreFichero);
    }

    // Agrega una pelicula pasandole el objeto Pelicula por parametro.
    public boolean agregarPelicula(Pelicula pelicula) {
        return peliculaRepositorio.crearPelicula(pelicula);
    }

    // Obtiene la lista de todas las peliculas
    public List<Pelicula> obtenerPeliculas(String nombreFichero) {
        peliculaRepositorio.cargarDesdeXML(nombreFichero);
        return peliculaRepositorio.obtenerTodas();
    }

    // Pasa por parametro el titulo y busca
    public Pelicula buscarPeliculaPorTitulo(String titulo) {
        return peliculaRepositorio.buscarPorTitulo(titulo);
    }

    // Llama al modificador
    public boolean modificarPelicula(String tituloOriginal, Pelicula nuevaPelicula) {
        return peliculaRepositorio.actualizarPelicula(tituloOriginal, nuevaPelicula);
    }

    // Elimina la pelicula
    public boolean eliminarPelicula(String titulo) {
        return peliculaRepositorio.eliminarPorTitulo(titulo);
    }
}