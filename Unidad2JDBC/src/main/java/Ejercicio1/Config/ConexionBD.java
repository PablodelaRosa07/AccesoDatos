package Ejercicio1.Config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {

	private static final Properties PROPS = cargarPropiedades();

	private ConexionBD() {
	}

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(
				PROPS.getProperty("db.url"),
				PROPS.getProperty("db.user"),
				PROPS.getProperty("db.password"));
	}

	private static Properties cargarPropiedades() {
		Properties p = new Properties();
		try (InputStream in = ConexionBD.class.getClassLoader().getResourceAsStream("database.properties")) {
			if (in == null) {
				throw new IllegalStateException("No se encuentra database.properties en resources");
			}
			p.load(in);
		} catch (IOException e) {
			throw new IllegalStateException("Error al leer database.properties", e);
		}
		return p;
	}
}
