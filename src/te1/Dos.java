/*
 *  Flujos de caracteres: (BufferedReader, BufferedWriter) (1,5 puntos)
Crea un programa en Java que lea un archivo de texto y determine cuál es la palabra más larga que contiene. 
El programa debe mostrar esa palabra por pantalla.

Como el enunciado pide escribir por pantalla y también dice que usemos BufferedWriter, voy a 
escribir en pantalla y además escribir en archivo.

*/

package te1;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.BufferedWriter;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Dos {

	public static void main(String[] args) {

		// almacenar palabra mas larga
		String palabraMasLarga = "";

		// Creo el objeto file con la ruta del archivo para leer
		File archivoLectura = new File("resources" + File.separator + "files" + File.separator + "cancion.txt");

		// Creo el objeto file con la ruta del archivo para escribir
		File archivoEscritura = new File(
				"resources" + File.separator + "files" + File.separator + "cancionPalabraMasLarga.txt");

		try (BufferedReader archivoBR = new BufferedReader(new FileReader(archivoLectura));
				BufferedWriter archivoBW = new BufferedWriter(new FileWriter(archivoEscritura))) {

			String lineaLeida;
			while ((lineaLeida = archivoBR.readLine()) != null) {
				// busco la palabra más larga
				String[] lineaLeidaArray = lineaLeida.split("\\s+");
				for (String palabra : lineaLeidaArray) {
					if (palabra.length() > palabraMasLarga.length()) {
						palabraMasLarga = palabra;
					}
				}
			}
			// Imprimir palabra más larga según enunciado
			System.out.println(palabraMasLarga);
			// Usar BufferedWriter según enunciado
			archivoBW.write(palabraMasLarga);

		} catch (FileNotFoundException fnf) {
			System.out.println("Archivo no encontrado: " + fnf.getLocalizedMessage());
		} catch (IOException ioe) {
			System.out.println("Excepcion E/S: " + ioe.getMessage());
		}

	}

}
