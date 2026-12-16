package BoletinXMLescribiendoFichero;


import java.util.ArrayList;
import java.util.List;

// Funciones explicadas en ejemplo Pelicula
public class ProductoRepositorio {

    private List<Producto> listaProductos;
    private XMLDomProductos xmlDomProductos;

    public ProductoRepositorio() {
        this.listaProductos = new ArrayList<Producto>();
        this.xmlDomProductos = new XMLDomProductos();
    }

    public void cargarDesdeFichero(String nombreFichero) {
        List<Producto> cargados = xmlDomProductos.cargarProductos(nombreFichero);
        this.listaProductos = new ArrayList<Producto>(cargados);
    }

    public List<Producto> obtenerTodos() {
        return new ArrayList<Producto>(this.listaProductos);
    }

    public boolean guardarProducto(Producto producto) {
        boolean guardado = false;
        if (producto != null) {
            this.listaProductos.add(producto);
            guardado = true;
        }
        return guardado;
    }

    public boolean actualizarProducto(Producto productoActualizado) {
        boolean actualizado = false;
        if (productoActualizado != null) {
            int i = 0;
            boolean encontrado = false;
            while (i < this.listaProductos.size() && !encontrado) {
                Producto actual = this.listaProductos.get(i);
                if (actual != null && actual.getId() == productoActualizado.getId()) {
                    this.listaProductos.set(i, productoActualizado);
                    actualizado = true;
                    encontrado = true;
                }
                i++;
            }
        }
        return actualizado;
    }

    public boolean eliminarPorId(int id) {
        boolean eliminado = false;
        int i = 0;
        boolean encontrado = false;
        while (i < this.listaProductos.size() && !encontrado) {
            Producto actual = this.listaProductos.get(i);
            if (actual != null && actual.getId() == id) {
                this.listaProductos.remove(i);
                eliminado = true;
                encontrado = true;
            }
            i++;
        }
        return eliminado;
    }

    public boolean exportarXML(List<Producto> productos, String nombreFicheroSalida) {
        return xmlDomProductos.generarXMLProductos(productos, nombreFicheroSalida);
    }
}