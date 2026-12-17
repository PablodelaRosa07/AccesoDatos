package BoletinXMLescribiendoFichero;


import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class ProductoService {

    private ProductoRepositorio productoRepositorio;
    private String rutaResources;

    public ProductoService() {
        this.productoRepositorio = new ProductoRepositorio();
        this.rutaResources = "src/main/resources/Lectura/";
    }

    public List<Producto> obtenerProductos(String nombreFichero) {
        productoRepositorio.cargarDesdeFichero(nombreFichero);
        return productoRepositorio.obtenerTodos();
    }

    public List<Producto> listarProductos() {
        return productoRepositorio.obtenerTodos();
    }

    public List<Producto> obtenerProductosConStockMenorQue(int unidadesLimite) {
        List<Producto> resultado = new ArrayList<Producto>();
        List<Producto> todos = productoRepositorio.obtenerTodos();

        for (int i = 0; i < todos.size(); i++) {
            Producto p = todos.get(i);
            if (p != null && p.getStock() < unidadesLimite) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Producto> retiraDeVentaProductos(List<Producto> productos) {
        List<Producto> modificados = new ArrayList<Producto>();
        if (productos != null) {
            for (int i = 0; i < productos.size(); i++) {
                Producto p = productos.get(i);
                if (p != null && p.getStock() < 5) {
                    p.setEnVenta(false);
                    productoRepositorio.actualizarProducto(p);
                    modificados.add(p);
                }
            }
        }
        return modificados;
    }

    public boolean generarJSONProductosStockMenorA5(String nombreFicheroSalida) {
        boolean generado = false;
        List<Producto> productosMenorA5 = obtenerProductosConStockMenorQue(5);
        retiraDeVentaProductos(productosMenorA5);

        if (nombreFicheroSalida != null) {
            File fichero = new File(this.rutaResources + nombreFicheroSalida);
            String json = construirJSON(productosMenorA5);
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fichero))) {
                writer.write(json);
                generado = true;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return generado;
    }

    public boolean generarXMLProductosStockMenorA5(String nombreFicheroSalida) {
        List<Producto> productosMenorA5 = obtenerProductosConStockMenorQue(5);
        retiraDeVentaProductos(productosMenorA5);
        return productoRepositorio.exportarXML(productosMenorA5, nombreFicheroSalida);
    }

    private String construirJSON(List<Producto> productos) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"productos\": [\n");

        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            sb.append("    {\n");
            sb.append("      \"id\": ").append(p.getId()).append(",\n");
            sb.append("      \"enVenta\": ").append(p.isEnVenta()).append(",\n");
            sb.append("      \"nombre\": \"").append(escaparJSON(p.getNombre())).append("\",\n");
            sb.append("      \"precio\": ").append(p.getPrecio()).append(",\n");
            sb.append("      \"stock\": ").append(p.getStock()).append("\n");
            sb.append("    }");
            if (i < productos.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }

        sb.append("  ]\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String escaparJSON(String texto) {
        String limpio = "";
        if (texto != null) {
            limpio = texto.replace("\\", "\\\\").replace("\"", "\\\"");
        }
        return limpio;
    }
}