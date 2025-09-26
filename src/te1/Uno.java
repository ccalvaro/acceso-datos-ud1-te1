/**
 * Flujos de caracteres: (FileReader, FileWriter) (1,5 puntos)
Escribe un programa en Java que lea una línea de texto desde un archivo y devuelva la misma línea, 
pero con las palabras invertidas individualmente. Es decir, si el archivo contiene "Hola Mundo", 
el archivo de salida debería contener "aloH odnuM".
 */
package te1;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Uno {

	public static void main(String[] args) {

		// Creo el objeto file con la ruta del archivo para leer
		File archivoLectura = new File("resources" + File.separator + "files" + File.separator + "texto.txt");

		// Creo el objeto file con la ruta del archivo para escribir
		File archivoEscritura = new File(
				"resources" + File.separator + "files" + File.separator + "textoInvertido.txt");

		// en el file writer, al no poner un append = true sobreescribe el fichero
		try (FileReader archivoFR = new FileReader(archivoLectura);
				FileWriter archivoFW = new FileWriter(archivoEscritura)) {
			// bucle para leer el archivo completo
			int i;
			ArrayList<Character> palabraLeida = new ArrayList<Character>();
			while ((i = archivoFR.read()) != -1) {
				char caracter = (char) i;
				// separo cada palabra del archivo
				if (caracter == ' ') {
					// aquí le doy la vuelta a lo que tengo en palabraLeida y escribo en el archivo
					invertirEscribirArchivo(palabraLeida, archivoFW);
					archivoFW.write(" ");
					// Vacio el ArrayList para guardar la siguiente palabra
					palabraLeida.clear();
				} else {
					palabraLeida.add((char) i);
				}
			}
			// Cuando se acaba el archivo todavía hay que escribir la última palabra
			invertirEscribirArchivo(palabraLeida, archivoFW);
		} catch (FileNotFoundException fnf) {
			System.out.println("Archivo para leer no encontrado");
		} catch (IOException ioe) {
			System.out.println("Excepcion E/S: " + ioe.getMessage());
		}
	}

	public static void invertirEscribirArchivo(ArrayList<Character> palabraLeida, FileWriter archivoFW)
			throws IOException {
		Collections.reverse(palabraLeida);
		for (char palabra : palabraLeida) {
			archivoFW.write(palabra);
		}
	}

}
