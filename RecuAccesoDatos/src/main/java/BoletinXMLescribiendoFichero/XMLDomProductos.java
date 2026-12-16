package BoletinXMLescribiendoFichero;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

// Se puede copiar tal cual cambiando algunos atributos. EN CASO DE DUDA MIRAR EL EJERCICIO DE PELICULAS.
public class XMLDomProductos { 

    private String rutaResources;

    public XMLDomProductos() {
        this.rutaResources = "src/main/resources/";
    }

    // Obtiene el xml
    public Document getDocumentFromXML(String nombreFichero) {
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
        return doc;
    }

   
    public List<Producto> cargarProductos(String nombreFichero) {
        List<Producto> productos = new ArrayList<Producto>();
        Document doc = getDocumentFromXML(nombreFichero);

        if (doc != null) {
            NodeList nodos = doc.getElementsByTagName("Producto");
            for (int i = 0; i < nodos.getLength(); i++) {
                Node nodo = nodos.item(i);
                if (nodo != null && nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element elem = (Element) nodo;

                    // Obtiene el texto del atributo y lo parsea con la función
                    int id = parsearEntero(elem.getAttribute("id"));
                    // Parsea de String a boolean
                    boolean enVenta = Boolean.parseBoolean(elem.getAttribute("enVenta").trim());
                    String nombre = obtenerTexto(elem, "Nombre");
                    double precio = parsearDouble(obtenerTexto(elem, "Precio"));
                    int stock = parsearEntero(obtenerTexto(elem, "Stock"));

                    // Crea producto con los textos ya parseados
                    Producto p = new Producto(id, enVenta, nombre, precio, stock);
                    productos.add(p);
                }
            }
        }
        return productos;
    }

    // Crea el xml nuevo
    public boolean generarXMLProductos(List<Producto> productos, String nombreFicheroSalida) {
        boolean generado = false;
        if (productos != null && nombreFicheroSalida != null) {
            try {
                DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                DocumentBuilder builder = factory.newDocumentBuilder();
                // Crea el documento
                Document doc = builder.newDocument();

                // La ruta, es decir, el nodo principal
                Element root = doc.createElement("ListaProductos");
                // Añade como nodo hijo al fichero.
                doc.appendChild(root);

                // Recoore la lista de productos
                for (int i = 0; i < productos.size(); i++) {
                	// Obtiene el producto
                    Producto p = productos.get(i);
                    if (p != null) {
                    	// Crea el elemento Producto
                        Element elemProducto = doc.createElement("Producto");
                        // Añades atributos dentro del elemento como String
                        elemProducto.setAttribute("id", String.valueOf(p.getId()));
                        elemProducto.setAttribute("enVenta", String.valueOf(p.isEnVenta()));

                        // Crea el elemento Nombre
                        Element elemNombre = doc.createElement("Nombre");
                        // No tiene atributos, metes el texto normal
                        elemNombre.setTextContent(p.getNombre());
                        // Lo metes al nodo padre ("Producto"). UN ELEMENTO HIJO SIEMPRE HAY QUE AÑADIRLO AL PADRE
                        elemProducto.appendChild(elemNombre);

                        Element elemPrecio = doc.createElement("Precio");
                        elemPrecio.setTextContent(String.valueOf(p.getPrecio()));
                        elemProducto.appendChild(elemPrecio);

                        Element elemStock = doc.createElement("Stock");
                        elemStock.setTextContent(String.valueOf(p.getStock()));
                        elemProducto.appendChild(elemStock);

                        // Añades al nodo principal el padre de todo una vez que ya está creado.
                        root.appendChild(elemProducto);
                    }
                }

                // Esto siempre así, vuelca un árbol DOM a un archivo o salida
                TransformerFactory transformerFactory = TransformerFactory.newInstance();
                Transformer transformer = transformerFactory.newTransformer();
                transformer.setOutputProperty(OutputKeys.INDENT, "yes");
                // Si esta linea da error, quitala
                transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

                // Esto siempre asi
                DOMSource source = new DOMSource(doc);
                StreamResult result = new StreamResult(new File(this.rutaResources + nombreFicheroSalida));
                transformer.transform(source, result);
                
                // Truco rápido para examen
                // Si el fichero no te está saliendo donde esperas, 
                // cambia temporalmente el destino a new StreamResult(System.out) para ver si el XML se genera bien por consola, 
                // y luego vuelve a new StreamResult(new File(...)).
                
                
                
                generado = true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return generado;
    }

    // Obtiene el texto de ls etiquetas
    private String obtenerTexto(Element padre, String etiqueta) {
        String texto = "";
        if (padre != null && etiqueta != null) {
            NodeList lista = padre.getElementsByTagName(etiqueta);
            if (lista != null && lista.getLength() > 0 && lista.item(0) != null) {
                texto = lista.item(0).getTextContent().trim();
            }
        }
        return texto;
    }

    // Parsea el String a un entero
    private int parsearEntero(String valor) {
        int numero = 0;
        if (valor != null && !valor.trim().isEmpty()) {
            try {
                numero = Integer.parseInt(valor.trim());
            } catch (NumberFormatException e) {
                numero = 0; // Si no se puede parsear, el numero = 0 para que no haya error al crear el objeto despues
            }
        }
        return numero;
    }

 // Parsea el String a un double
    private double parsearDouble(String valor) {
        double numero = 0.0;
        if (valor != null && !valor.trim().isEmpty()) {
            try {
                numero = Double.parseDouble(valor.trim());
            } catch (NumberFormatException e) {
                numero = 0.0;
            }
        }
        return numero;
    }
}