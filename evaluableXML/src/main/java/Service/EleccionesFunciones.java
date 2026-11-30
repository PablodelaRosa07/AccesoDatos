package Service;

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

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import Exception.EleccionesException;
import Models.ColegioElectoral;
import Models.Sindicato;
import Models.VotosSindicato;

public class EleccionesFunciones {

private static final Logger logger = LogManager.getLogger(ServicioElecciones.class);
	
	private final String rutaResources;

    

    public EleccionesFunciones() {
		super();
		this.rutaResources = "src/main/resources/";
	}

    public EleccionesFunciones(String rutaResources) {
		super();
		this.rutaResources = rutaResources;
	}


	public Document getDocumentFromXML(String nombreFichero) { 
        Document doc = null;
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance(); 
            DocumentBuilder builder = factory.newDocumentBuilder();					
            doc = builder.parse(new File(rutaResources + nombreFichero));			
            doc.getDocumentElement().normalize();									
        } catch (Exception e) {
            e.printStackTrace();
        }
        return doc;
    }
	
	
	
	public List<VotosSindicato> leerTodosRecuentosVotos(String nombreFichero) throws Exception{
    	List<VotosSindicato> votosSindicatosLista = new ArrayList<VotosSindicato>();
    	

        Document doc = getDocumentFromXML(nombreFichero);
        
        if (doc != null) {
            NodeList nodos = doc.getElementsByTagName("votosSindicato"); 			 
            for (int i = 0; i < nodos.getLength(); i++) { 					
                Node nodo = nodos.item(i);   							
                if (nodo.getNodeType() == Node.ELEMENT_NODE) {				
                    Element elem = (Element) nodo;							
                    String sindicato = obtenerTextoAtributo(elem, "sindicato");
                    String numVotos = obtenerTexto(elem, "numVotos");
                    
                    
                    List<ColegioElectoral> colegioElectoralLista = new ArrayList<ColegioElectoral>();
  
                    String colegio = obtenerTextoAtributo(elem, "codigo");	
                    String nombre = obtenerTexto(elem, "nombre");
                    String localidad = obtenerTexto(elem, "localidad");
                    
                    ColegioElectoral colegioElectoral = new ColegioElectoral(colegio, nombre, localidad);
					colegioElectoralLista.add(colegioElectoral);
					if (colegioElectoralLista.isEmpty()) {
						throw new EleccionesException("No se ha podido crear el Colegio");
					}
					
					
					Integer numVotos2 = 0;
                    try {
                    	numVotos2 = Integer.parseInt(numVotos); 
                    } catch (Exception e) {
						logger.error("No es un string");
					}
                    
                     
                    
                   
                    ColegioElectoral colElec = null;
                    if (!colegioElectoralLista.isEmpty()) {
                        colElec = new ColegioElectoral(colegioElectoralLista.get(0).getCodigo(), colegioElectoralLista.get(0).getNombre(), colegioElectoralLista.get(0).getLocalidad());
                    }

                    
                    Sindicato sind = null;
                    
                    if (sindicato.equals("ANPE")) {
                    	sind = Sindicato.ANPE;
                    }
                    if (sindicato.equals("CCOO")) {
                    	sind = Sindicato.CCOO;
                    }
                    if (sindicato.equals("CGT")) {
                    	sind = Sindicato.CGT;
                    }
                    if (sindicato.equals("CSIF")) {
                    	sind = Sindicato.CSIF;
                    }
                    if (sindicato.equals("UGT")) {
                    	sind = Sindicato.UGT;
                    }
                    if (sindicato.equals("USTEA")) {
                    	sind = Sindicato.USTEA;
                    }
                    
                    
                    
                    
                    	
                    try {
                        VotosSindicato vs = new VotosSindicato(colElec, sind, numVotos2);
                        votosSindicatosLista.add(vs);
                    } catch (EleccionesException e) {
                        logger.error("No se ha podido crear VotoSindicato");
                    }
                    
                }	
                
            }
           }
        return votosSindicatosLista;
        }
                    
                    														
             

        
                    

    	
    
	
	
	private String obtenerTexto(Element padre, String etiqueta) {
        String texto = "";
        boolean encontrado = false;
        NodeList hijos = padre.getChildNodes();				// Devuelve una lista (NodeList) con todos los hijos directos de un nodo, en el orden en que aparecen en el XML.
        for (int i = 0; i < hijos.getLength() && !encontrado; i++) {
            Node hijo = hijos.item(i);
            if (hijo.getNodeType() == Node.ELEMENT_NODE && hijo.getNodeName().equals(etiqueta)) {
                texto = hijo.getTextContent().trim();
                encontrado = true;
            }
        }
        return texto;
    }
	
	
	private String obtenerTextoAtributo(Element padre, String etiqueta) {		 // Obtiene el texto de la etiqueta		
        String texto = padre.getAttribute(etiqueta);
        
        if (texto != null && texto != "") {	
            texto = padre.getAttribute(etiqueta).trim();						
        }
        return texto;															
    }
	
	
	
	public boolean registrarRecuentoVotos(List<VotosSindicato> votosSindicatosLista, String rutaFichero, Sindicato sindicato, int numVotos, String colegioElectoral) {
		boolean guardadoCorrectamente = false; 

		if (votosSindicatosLista != null && rutaFichero != null && !rutaFichero.isEmpty()) {
			try {
				DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
				DocumentBuilder builder = factory.newDocumentBuilder();
				Document documento = builder.newDocument();

				Element raizElecciones = documento.createElement("votaciones"); 
				documento.appendChild(raizElecciones); 
				
				boolean encontrado = false;

				for (int i = 0; i < votosSindicatosLista.size(); i++) { 
					VotosSindicato votosSindicato = votosSindicatosLista.get(i); 

					if (votosSindicato != null) { 
						Element elementoVotoSindicato = documento.createElement("votosSindicato"); 
						
						
						if (String.valueOf(votosSindicato.getSindicato()) != null && !String.valueOf(votosSindicato.getSindicato()).trim().isEmpty()) {
							elementoVotoSindicato.setAttribute("sindicato", String.valueOf(votosSindicato.getSindicato())); 
						}
						raizElecciones.appendChild(elementoVotoSindicato); 
				

						Element elementoCodigoColegio = documento.createElement("colegio");
						if (String.valueOf(votosSindicato.getColegioElectoral()) != null && !String.valueOf(votosSindicato.getColegioElectoral().getCodigo()).trim().isEmpty()) {
							elementoVotoSindicato.setAttribute("codigo", String.valueOf(votosSindicato.getColegioElectoral().getCodigo())); 
						}
						raizElecciones.appendChild(elementoCodigoColegio); 
						
						Element elementoNombreColegio = documento.createElement("nombre");
						if (votosSindicatosLista.get(i).getColegioElectoral().getNombre().equals(colegioElectoral)) {
							elementoNombreColegio.setTextContent(colegioElectoral);
							elementoCodigoColegio.appendChild(elementoNombreColegio);
						}
						else {
							elementoNombreColegio.setTextContent(String.valueOf(votosSindicato.getColegioElectoral().getNombre()));
							elementoCodigoColegio.appendChild(elementoNombreColegio);
						}
	
						Element elementoLocalidadColegio = documento.createElement("localidad");
						elementoLocalidadColegio.setTextContent(String.valueOf(votosSindicato.getColegioElectoral().getLocalidad()));
						elementoCodigoColegio.appendChild(elementoLocalidadColegio);
						
						Element elementoNumVotos = documento.createElement("numVotos");
						elementoLocalidadColegio.setTextContent(String.valueOf(votosSindicato.getNumVotos()));
						elementoVotoSindicato.appendChild(elementoNumVotos);
			
						
					}
					if (votosSindicatosLista.get(i).getColegioElectoral().getCodigo().equals(colegioElectoral)) {
						if (votosSindicatosLista.get(i).getSindicato().toString().equals(sindicato)) {
							encontrado = true;
						}
					}
					
				}
				
				if (!encontrado) {

					Element elementoVotoSindicato = documento.createElement("votosSindicato"); 
					
					elementoVotoSindicato.setAttribute("sindicato", String.valueOf(sindicato)); 
					raizElecciones.appendChild(elementoVotoSindicato); 
			

					Element elementoCodigoColegio = documento.createElement("colegio");
					elementoVotoSindicato.setAttribute("colegio", String.valueOf(colegioElectoral)); 
					raizElecciones.appendChild(elementoCodigoColegio); 
					
					Element elementoNombreColegio = documento.createElement("nombre");
					Element elementoLocalidadColegio = documento.createElement("localidad");
					if (colegioElectoral.equals("SE-001")) {
						elementoNombreColegio.setTextContent("Mesa Sevilla Centro");
						elementoLocalidadColegio.setTextContent("Sevilla");
					}
					if (colegioElectoral.equals("SE-002")) {
						elementoNombreColegio.setTextContent("Mesa Aljarafe");
						elementoLocalidadColegio.setTextContent("Mairena del Aljarafe");
					}
					if (colegioElectoral.equals("SE-003")) {
						elementoNombreColegio.setTextContent("Mesa Vega del Guadalquivir");
						elementoLocalidadColegio.setTextContent("Lora del Río");
					}
					if (colegioElectoral.equals("SE-004")) {
						elementoNombreColegio.setTextContent("Mesa Sierra Norte");
						elementoLocalidadColegio.setTextContent("Constantina");
					}
					if (colegioElectoral.equals("SE-005")) {
						elementoNombreColegio.setTextContent("Mesa Campiña");
						elementoLocalidadColegio.setTextContent("Écija");
					}
					if (colegioElectoral.equals("SE-006")) {
						elementoNombreColegio.setTextContent("Mesa Bajo Guadalquivir");
						elementoLocalidadColegio.setTextContent("Utrera");
					}
					elementoCodigoColegio.appendChild(elementoNombreColegio);				
					elementoCodigoColegio.appendChild(elementoLocalidadColegio);
					
					Element elementoNumVotos = documento.createElement("numVotos");
					elementoLocalidadColegio.setTextContent(String.valueOf(numVotos));
					elementoVotoSindicato.appendChild(elementoNumVotos);
					
				}
				

				TransformerFactory transformerFactory = TransformerFactory.newInstance(); // Crea el transformador que convertirá el árbol DOM en texto XML.
				Transformer transformer = transformerFactory.newTransformer();
				transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8"); // Indica que el archivo se codifique en UTF-8.
				transformer.setOutputProperty(OutputKeys.INDENT, "yes");
				transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

				DOMSource origen = new DOMSource(documento); // Envuelve el Document en memoria como origen de datos.
				StreamResult destino = new StreamResult(new File(rutaFichero)); // Indica el archivo de destino en disco donde se escribirá el XML.
				transformer.transform(origen, destino); 

				guardadoCorrectamente = true;
			} catch (Exception e) {
				logger.error("Error al guardar las elecciones en el fichero XML: " + rutaFichero, e);
				guardadoCorrectamente = false;
			}
		} else {
			logger.error("La lista de elecciones o la ruta del fichero no son validas");
			guardadoCorrectamente = false;
		}

		return guardadoCorrectamente;
	}
}
