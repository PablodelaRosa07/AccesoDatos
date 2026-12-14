package BoletinJSONaCSVimportanteExplicado.Ejercicio1;

import java.io.FileReader;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;



public class Repository {

	private List<Libro> listaTodo;

    public Repository() {
        this.listaTodo = new ArrayList<>();
    }

    public List<Libro> leerFicherosJson(String rutaLibros, String rutaAutores) {
        Gson gson = new Gson();
        List<Libro> listaLibros = new ArrayList<>();
        List<Libro> listaAutoresLibros = new ArrayList<>();

        // Se crea dentro del parentesis para no tener que cerrarlo despues.
        // FileReader lee por digito no por linea.
        try (FileReader readerLibros = new FileReader(rutaLibros)) {
        	
        	// Crea una tabla de Libro para meter lo que el reader está leyendo de libros y lo convierte en lista
            Libro[] arrayLibros = gson.fromJson(readerLibros, Libro[].class);
            if (arrayLibros != null) {
                listaLibros = new ArrayList<>(Arrays.asList(arrayLibros));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Igual que el anterior, lee un json dentro de un json, en este caso autores dentro de libros.
        try (FileReader readerAutores = new FileReader(rutaAutores)) {
        	
        	// Crea una tabla de Libro para meter lo que el reader está leyendo de autores y lo convierte en lista
            Libro[] arrayAutoresLibros = gson.fromJson(readerAutores, Libro[].class);
            if (arrayAutoresLibros != null) {
                listaAutoresLibros = Arrays.asList(arrayAutoresLibros);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Con el primer for elijo un libro de la lista principal (listaLibros)
        for (Libro libro : listaLibros) {
        	
        	// Con el segundo for busco su pareja en la segunda lista (listaAutoresLibros) comparando el ISBN.
            for (Libro aux : listaAutoresLibros) {
            	// Comparo ambos libros (isbn)
                if (aux.getIsbn() != null && aux.getIsbn().equals(libro.getIsbn())) {
                    if (aux.getAutor() != null) {
                    	// Meto el objeto Autor de la lista secundaria al objeto Libro.
                        libro.setAutor(aux.getAutor());  
                    }
                    if ((libro.getEditorial() == null || libro.getEditorial().trim().isEmpty()) && aux.getEditorial() != null) {
                        // Igual pero con editorial
                    	libro.setEditorial(aux.getEditorial());
                    }
                }
            }
        }

        // Devolvemos la lista leída para que el servicio la procese y guarde ordenadamente
        List<Libro> resultado = listaLibros;
        return resultado; // Único return
    }

    public void guardar(Libro libro) {
        listaTodo.add(libro);
    }
    
    public boolean eliminarPorIsbn(String isbn) {
        boolean eliminado = false;
        Libro libroEncontrado = null;

        // Recorre la lista de todo
        for (Libro libro : listaTodo) {
        	// Si se encuentra el isbn:
            if (libro.getIsbn() != null && libro.getIsbn().equals(isbn)) {
            	// LibroEncontrado se convierte en el libro.
                libroEncontrado = libro;
            }
        }

        // Si despues de buscar por isbn, se encuentra:
        if (libroEncontrado != null) {
        	// Se elimina de la lista.
            listaTodo.remove(libroEncontrado);
            eliminado = true;
        }

        return eliminado; // Único return
    }

    public List<Libro> obtenerPorPais(String pais) {
        List<Libro> librosFiltrados = new ArrayList<>();

        // Si el país no es null.
        if (pais != null) {
            for (Libro libro : listaTodo) {
            	// Obtiene el pais del autor
                if (libro.getAutor() != null && libro.getAutor().getPais() != null) {
                    if (libro.getAutor().getPais().equalsIgnoreCase(pais)) {
                    	// Se añade a la lista el libro filtrado por el país
                        librosFiltrados.add(libro);
                    }
                }
            }
        }

        return librosFiltrados; // Único return
    }

    public List<Libro> obtenerTodos() {
        List<Libro> resultado = listaTodo;
        return resultado; // Único return
    }
}
