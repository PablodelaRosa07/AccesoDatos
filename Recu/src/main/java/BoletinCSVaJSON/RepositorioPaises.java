package BoletinCSVaJSON;

import java.io.BufferedReader;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class RepositorioPaises {
	private static final Logger logger = LogManager.getLogger(RepositorioPaises.class);

	// Lee fichero CSV pasandole la ruta y una lista para guardar ahí
	public List<Pais> leerFichero(String ficheroRuta, List<Pais> listaPaises) throws IOException {
		// Crea una lista para guardar cada linea por separado.
		List<String> listaLineas = new ArrayList<>();
		
		// De esta forma lee por linea, no por caracter. Escanea el fichero.
		try (BufferedReader fichero = new BufferedReader(new FileReader(ficheroRuta));
			 Scanner sc = new Scanner(fichero)) {
			
			// Mientras el escaner tenga siguiente linea
			while (sc.hasNextLine()) {
				String linea = sc.nextLine();
				// Añade a la lista de lineas para guardarlas por separado.
				listaLineas.add(linea);			
			}
		}
		
		// Recorre la lista de lineas
		for (int i = 1; i < listaLineas.size(); i++) {
			// Crea una lista VACÍA para separar cada linea con split.
			String[] tablaSeparada = listaLineas.get(i).split(",");
			
			// Si la linea separada con split tiene mas de 5 atributos:
			if (tablaSeparada.length >= 5) {
				// Coge los diferentes atributos y los guarda en variables.
				String nombre = tablaSeparada[0].trim();
				String continente = tablaSeparada[1].trim();
				// Parsea el numero para guardarlo como tal
				double poblacion = Double.parseDouble(tablaSeparada[2].trim());
				
				// Crea una lista de idiomas poruqe pueden haber más de 1 idioma por pais.
				List<String> listaIdiomas = new ArrayList<>(Arrays.asList(tablaSeparada[3].trim().split(" ")));
				String moneda = tablaSeparada[4].trim();
	
				// Crea un pais con las variables de la linea y lo mete en la lista
				Pais pais = new Pais(nombre, continente, poblacion, listaIdiomas, moneda);
				listaPaises.add(pais);		
			} // SE BORRA LA TABLA PORQUE SE CREA UNA NUEVA AL PRINCIPIO, LA TABLA ES TEMPORAL
		}
		// Returnea la lista de paises, cada indice es una linea del csv
		return listaPaises;
	}

	// Reescribe el fichero completo, tanto para añadir los paises ya existentes o crear nuevos.
	public void guardarFichero(String ficheroRuta, List<Pais> listaPaises) throws IOException {
	    // Escribe por linea
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(ficheroRuta))) {
	        // Escribir la cabecera del CSV
	        bw.write("Nombre,Continente,Población,Idioma,Moneda");
	        // Crea una nueva linea
	        bw.newLine();

	        // Escribir cada país recorriendo la lista
	        for (Pais pais : listaPaises) {
	            // Unir los idiomas de la lista separados por espacio para el CSV
	            String idiomasStr = String.join(" ", pais.getIdiomas());
	            
	            // Construye la linea obteniendo los atributos del pais
	            String linea = pais.getNombre() + "," +pais.getContinente() + "," +pais.getPoblacion() + "," +idiomasStr + "," +pais.getMoneda();
	            
	            // Escribe esa linea               
	            bw.write(linea);
	            bw.newLine();
	        }
	        logger.info("Fichero CSV actualizado correctamente en: " + ficheroRuta);
	    } catch (IOException e) {
	        logger.error("Error al guardar el fichero CSV: " + e.getMessage());
	    }
	}
	
	public void exportarPaisesPorContinente(String continenteBuscado, List<Pais> listaPaises) throws IOException {
		List<Pais> paisesFiltrados = new ArrayList<>();
		
		// Recorre la lista
		for (Pais pais : listaPaises) {
			// Si el continente del pais coincide con el continente que se busca:
			if (pais.getContinente().equalsIgnoreCase(continenteBuscado)) {
				// Añade el pais a la lista
				paisesFiltrados.add(pais);
			}
		}
		
		// El nombre del fichero es el nombre más .json
		String nombreFichero = continenteBuscado + ".json";

		try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreFichero))) {
			// Construye el builder del json
			StringBuilder jsonBuilder = new StringBuilder();
			// Un json siempre empieza asi
			jsonBuilder.append("[");
			
			for (int i = 0; i < paisesFiltrados.size(); i++) {
				// Obtiene el pais de los paises filtrados por continente
				Pais p = paisesFiltrados.get(i);
				
				// Pablo del futuro, no te rayes, copia esto que así se construye bien el json
				jsonBuilder.append("{\"nombre\":\"" + p.getNombre() + "\",\"continente\":\"" + p.getContinente() + "\",\"poblacion\":" + p.getPoblacion() + ",\"idiomas\":[");
				
				// Esta parte es de idiomas, sigue estando dentro del jsonbuilder, HAZLO CUANDO HAYA QUE PONER UN JSON DENTRO DE OTRO, como el ejemplo de libro y autor
				List<String> idiomas = p.getIdiomas();
				for (int j = 0; j < idiomas.size(); j++) {
					jsonBuilder.append("\"").append(idiomas.get(j)).append("\"");
					if (j < idiomas.size() - 1) {
						jsonBuilder.append(",");
					}
				}
				
				jsonBuilder.append("],\"moneda\":\"")
				           .append(p.getMoneda())
				           .append("\"}");
				
				// Si todavia no ha escrito todos los paises, se pone una coma intermedia.
				if (i < paisesFiltrados.size() - 1) {
					jsonBuilder.append(",");
				}
			}
			// Para terminar el json
			jsonBuilder.append("]");
			
			// Escribe el json
			bw.write(jsonBuilder.toString());
			logger.info("Fichero JSON generado con éxito: " + nombreFichero);
		} catch (IOException e) {
			logger.error("Error al generar el fichero JSON: " + e.getMessage());
			throw e;
		}
	}
}