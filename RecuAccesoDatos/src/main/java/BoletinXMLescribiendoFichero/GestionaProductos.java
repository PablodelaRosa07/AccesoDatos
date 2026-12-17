package BoletinXMLescribiendoFichero;


import java.util.List;


public class GestionaProductos {

    public static void main(String[] args) {
        ProductoService servicio = new ProductoService();

        List<Producto> productos = servicio.obtenerProductos("Lectura/Productos.xml");
        System.out.println("--- Todos los productos ---");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println(productos.get(i));
        }

        List<Producto> stockMenor5 = servicio.obtenerProductosConStockMenorQue(5);
        System.out.println("--- Productos con stock menor a 5 ---");
        for (int i = 0; i < stockMenor5.size(); i++) {
            System.out.println(stockMenor5.get(i));
        }

        servicio.retiraDeVentaProductos(stockMenor5);

        boolean jsonOk = servicio.generarJSONProductosStockMenorA5("productosNOenVenta.json");
        System.out.println("\nJSON generado: " + jsonOk);

        boolean xmlOk = servicio.generarXMLProductosStockMenorA5("productosNOenVenta.xml");
        System.out.println("XML generado: " + xmlOk);
    }
}
