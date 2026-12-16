package BoletinXMLescribiendoFichero;

import java.util.Objects;

public class Producto {

    private int id;
    private boolean enVenta;
    private String nombre;
    private double precio;
    private int stock;

    public Producto() {
        this.id = 0;
        this.enVenta = false;
        this.nombre = "";
        this.precio = 0.0;
        this.stock = 0;
    }

    public Producto(int id, boolean enVenta, String nombre, double precio, int stock) {
        this.id = id;
        this.enVenta = enVenta;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isEnVenta() {
        return enVenta;
    }

    public void setEnVenta(boolean enVenta) {
        this.enVenta = enVenta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public int hashCode() {
        return Objects.hash(enVenta, id, nombre, precio, stock);
    }

    @Override
    public boolean equals(Object obj) {
        boolean iguales = false;
        if (this == obj) {
            iguales = true;
        } else if (obj != null && getClass() == obj.getClass()) {
            Producto other = (Producto) obj;
            iguales = this.id == other.id
                    && this.enVenta == other.enVenta
                    && Double.compare(this.precio, other.precio) == 0
                    && this.stock == other.stock
                    && Objects.equals(this.nombre, other.nombre);
        }
        return iguales;
    }

    @Override
    public String toString() {
        return "Producto [id=" + id + ", enVenta=" + enVenta + ", nombre=" + nombre
                + ", precio=" + precio + ", stock=" + stock + "]";
    }
}
