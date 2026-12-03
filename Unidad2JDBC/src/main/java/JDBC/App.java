package JDBC;

import java.sql.Connection;

import java.sql.DriverManager;

import java.sql.Statement;

import java.sql.ResultSet;

import java.sql.SQLException;



public class App {

    public static void main(String[] args) {

        //Abrimos la conexión capturando el posible error con URL, Usuario, Contraseña
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/bbdd", "root", "1907rbb2007");
        //Creamos el objeto Statement que nos permitira realizar Querys
        Statement statement = connection.createStatement();
        //A raiz del Statemet, obtenemos el resultado del executeQuery en un resultset
        ResultSet resultset = statement.executeQuery("SELECT * FROM articulos")) {
            //Ahora, por cada fila el resultset, realizamos las operaciones correspondientes
            while (resultset.next()) {
                int codigo = resultset.getInt("codigo");
                String descripcion = resultset.getString("Descripcion");
                Float precio = resultset.getFloat("Precio");
                System.out.println(codigo + "\t" + descripcion + "\t" + precio);
            }
       } catch (SQLException e) {
            System.out.println("Error en la conexion de la base de datos");
            e.printStackTrace();
        }
    }
}