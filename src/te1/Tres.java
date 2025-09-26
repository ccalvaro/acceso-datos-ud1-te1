/*
 * (Flujos binarios:InputStream) (1,5 puntos)
Realiza un programa en Java que lea la cabecera de un fichero PDF y verifique si realmente se trata de 
un archivo PDF válido. Para que un archivo sea un PDF válido, 
debe comenzar con la siguiente secuencia de bytes: {37, 80, 68, 70}. 
Si la cabecera no coincide con esta secuencia, el programa debe informar al usuario de que 
el archivo no es válido (1 punto)
 */

package te1;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;

public class Tres {

	public static void main(String[] args) {

		// firma de archivo pdf
		int[] esPDF = { 37, 80, 68, 70 };
		
		// firma leida del archivo proporcionado
		int[] firmaLeida = new int[4];

		// Creo el objeto file con la ruta del archivo para leer
		File archivoLectura = new File("resources" + File.separator + "files" + File.separator + "calendario.pdf");

		try (FileInputStream leerArchivo = new FileInputStream(archivoLectura)) {
			
			for (int i = 0; i < 4; i++) {
				firmaLeida[i] = leerArchivo.read();
			}
			
			if (Arrays.equals(esPDF, firmaLeida)) {
				System.out.println("El archivo proporcionado es un PDF válido");
			} else {
				System.out.println("ERROR: El archivo proporcionado NO es un PDF válido");
			}
			

		} catch (FileNotFoundException fnf) {
			System.out.println("No se ha encontrado el fichero pdf: " + fnf.getMessage());
		} catch (IOException ioe) {
			System.out.println("Excepcion E/S: " + ioe.getMessage());
		}

	}

}
