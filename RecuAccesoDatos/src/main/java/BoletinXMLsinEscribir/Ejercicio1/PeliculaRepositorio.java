package BoletinXMLsinEscribir.Ejercicio1;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;


public class PeliculaRepositorio {

    private String rutaResources;
    // Crea la lista de peliculas
    private List<Pelicula> listaPeliculas;

    // Constructores de la ruta del xml y de la lista sin parametros ()
    public PeliculaRepositorio() {
        this.rutaResources = "src/main/resources/Lectura/";
        this.listaPeliculas = new ArrayList<Pelicula>();
    }

    // Con parametros
    public PeliculaRepositorio(String rutaResources) {
        this.rutaResources = rutaResources;
        this.listaPeliculas = new ArrayList<Pelicula>();
    }

    // Pasa el objeto de la pelicula por parametro para añadirla a la lista
    public boolean crearPelicula(Pelicula pelicula) {
        boolean insertada = false;
        if (pelicula != null) {
            this.listaPeliculas.add(pelicula);
            insertada = true;
        }
        return insertada;
    }

    // Pasa el xml 
    public void cargarDesdeXML(String nombreFichero) {
    	// Llama a la funcion que se encarga de leer las peliculas para crear una lista de peliculas y meterlas ahí
        List<Pelicula> cargadas = leerPeliculasXML(nombreFichero);
        // Escribir this.listaPeliculas deja explícito que estás sobrescribiendo la lista interna del repositorio
        this.listaPeliculas = new ArrayList<Pelicula>(cargadas);
    }

    // Obtiene la lista de todas las peliculas.
    public List<Pelicula> obtenerTodas() {
        return new ArrayList<Pelicula>(this.listaPeliculas);
    }

    // Busca por título pasado por parametros
    public Pelicula buscarPorTitulo(String titulo) {
        Pelicula encontrada = null;
        if (titulo != null) {
            int i = 0;
            boolean hallada = false;
            
            // Recorre mientras no se acabe la lista y no haya sido hayada
            while (i < this.listaPeliculas.size() && !hallada) {
                Pelicula actual = this.listaPeliculas.get(i);
                
                // Si la pelicula de la lista coincide con la del parametro
                if (actual != null && titulo.equalsIgnoreCase(actual.getTitulo())) {
                    encontrada = actual;
                    hallada = true;
                }
                i++;
            }
        }
        return encontrada;
    }

    
    // Actualiza las peliculas pasando el titulo original para encontrarla, sigue el mismo procedimiento que lo anterior
    public boolean actualizarPelicula(String tituloOriginal, Pelicula nuevaPelicula) {
        boolean actualizada = false;
        if (tituloOriginal != null && nuevaPelicula != null) {
            int i = 0;
            boolean modificada = false;
            while (i < this.listaPeliculas.size() && !modificada) {
                Pelicula actual = this.listaPeliculas.get(i);
                if (actual != null && tituloOriginal.equalsIgnoreCase(actual.getTitulo())) {
                	// No la añade, hace un set para actualizarla, encontrando la peli original en la lista (i), y cambiandola por el objeto de la peli.
                    this.listaPeliculas.set(i, nuevaPelicula);
                    actualizada = true;
                    modificada = true;
                }
                i++;
            }
        }
        return actualizada;
    }

    // Igual, busca por titulo y borra
    public boolean eliminarPorTitulo(String titulo) {
        boolean eliminada = false;
        if (titulo != null) {
            int i = 0;
            boolean borrada = false;
            while (i < this.listaPeliculas.size() && !borrada) {
                Pelicula actual = this.listaPeliculas.get(i);
                if (actual != null && titulo.equalsIgnoreCase(actual.getTitulo())) {
                    this.listaPeliculas.remove(i);
                    eliminada = true;
                    borrada = true;
                }
                i++;
            }
        }
        return eliminada;
    }

    // Borra la lista principal.
    public void vaciarRepositorio() {
        this.listaPeliculas.clear();
    }

    // SIEMPRE ES ASÍ, COPIAR TAL CUAL
    private Document getDocumentFromXML(String nombreFichero) {
        Document doc = null;
        if (nombreFichero != null) {
            try {
                DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                DocumentBuilder builder = factory.newDocumentBuilder();
                doc = builder.parse(new File(this.rutaResources + nombreFichero));
                doc.getDocumentElement().normalize();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        // Returnea a representación en memoria en forma de árbol DOM del XML ya analizado y normalizado
        return doc;
    }

    // Lee el documento ya returneado de antes
    private List<Pelicula> leerPeliculasXML(String nombreFichero) {
    	// Crea la lista para meter las peliculas que se lean
        List<Pelicula> peliculas = new ArrayList<Pelicula>();
        // Llama a la funcion para crear el documento en memoria pasandole el fichero.
        Document doc = getDocumentFromXML(nombreFichero);

        if (doc != null) {
        	// Cada objeto donde haya más objetos dentro, es un nodo.
        	// Crea una lista con todos los nodos "pelicula" que haya en el xml.
            NodeList nodos = doc.getElementsByTagName("Pelicula");
            // Por tanto tienes que recorrer esa lista
            for (int i = 0; i < nodos.getLength(); i++) {
            	// Como en el la lista hay muchos nodos, vas metiendote nodo por nodo
                Node nodo = nodos.item(i);
                // Si el nodo actual de la lista no es nulo y es un elemento (SIEMPRE IGUAL)
                if (nodo != null && nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element elem = (Element) nodo;
                    // Llamas a la funcion pasandole el nodo padre (pelicula), y el atributo de ese nodo que quieres obtener (por ejemplo "Titulo")
                    String titulo = obtenerTexto(elem, "Titulo");
                    String duracion = obtenerTexto(elem, "Duracion");
                    String genero = obtenerTexto(elem, "Genero");
                    String sinopsis = obtenerTexto(elem, "sinopsis");
                    String fecha = obtenerTexto(elem, "Fecha");
                    String director = obtenerTexto(elem, "Director");
                    // Como este nodo tiene mas elementos dentro y no solo atributos como los anteriores, llamas a una funcion diferente.
                    List<String> listaActores = obtenerListaActores(elem);

                    // Creas la pelicula con los textos que recibes y la lista de actores (es una lista de los nombres de los actores, lista de String)
                    Pelicula p = new Pelicula(titulo, duracion, genero, sinopsis, fecha, director, listaActores);
                    // Añades la peli a la lista
                    peliculas.add(p);
                }
            }
        }
        return peliculas;
    }

    // Funcion especial para obtener los atributos de los objetos que hay dentro de un nodo hijo
    // Pasas por parametro el nodo padre ("Pelicula")
    private List<String> obtenerListaActores(Element padrePelicula) {
    	// Haces la lista para meter los nombres de los actores.
        List<String> actores = new ArrayList<String>();
        if (padrePelicula != null) {
        	// Sigues el mismo metodo que antes para obtener el texto.
            NodeList nodosActores = padrePelicula.getElementsByTagName("Actor");
            // Recorres la lista de nodos de actores porque son varios nodos, igual que antes.
            for (int i = 0; i < nodosActores.getLength(); i++) {
                Node nodoActor = nodosActores.item(i);
                if (nodoActor != null && nodoActor.getNodeType() == Node.ELEMENT_NODE) {
                	// El nombre del actor es el contenido del elemento
                    String nombreActor = nodoActor.getTextContent().trim();
                    if (!nombreActor.isEmpty()) {
                    	// Añade a a lista el nombre del actor
                        actores.add(nombreActor);
                    }
                }
            }
        }
        return actores;
    }

    // Obtienes el texto pasando el elemento padre ("Pelicula") y la etiqueta que buscas
    private String obtenerTexto(Element padre, String etiqueta) {
        String texto = "";
        if (padre != null && etiqueta != null) {
        	// Obtienes el texto byTagName, SI EL TEXTO ESTUVIERA DENTRO DE LA ETIQUETA SERÍA getAttribute
            NodeList lista = padre.getElementsByTagName(etiqueta);
            if (lista != null && lista.getLength() > 0 && lista.item(0) != null) {
                texto = lista.item(0).getTextContent().trim();
            }
        }
        return texto;
    }
}