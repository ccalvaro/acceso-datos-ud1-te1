/*
 *  Realiza un programa en Java que te permita visualizar los personajes de un tipo concreto (héroe o villano). 
 *  El programa recibe desde la línea de comandos el tipo de personaje y visualiza cuantos personajes hay de 
 *  dicho tipo y todos los datos de dichos personajes. Verifica que exista dicho tipo en el fichero, si no 
 *  existe saca un mensaje de error por pantalla. (1,5 puntos)
Nota: Hay que pensar que el fichero puede crecer en un futuro y aparecer nuevos tipos
*/

package te1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class Cuatroc {

	public static void main(String[] args) {

		// longitud de cada registro
		final int LONGITUD_REGISTRO = 110;

		// Creo el objeto file con la ruta del archivo para leer
		File archivoSH = new File("resources" + File.separator + "files" + File.separator + "Marvel.dat");

		// variables para manejar los datos
		String tipoLeido;
		int posicion = 0;
		int contador = 0;
		boolean existeTipo = false;

		try (RandomAccessFile archivoRAF = new RandomAccessFile(archivoSH, "r")) {

			System.out.print("Introduce un tipo de personaje: ");
			tipoLeido = Consola.leerString();

			// Primero recorro el archivo para contar la cantidad de personajes del tipo

			while (posicion < archivoRAF.length()) {
				archivoRAF.seek(posicion);
				// Saltar id
				archivoRAF.skipBytes(4); 
				// Saltar dni (9 chars × 2)
				archivoRAF.skipBytes(18); 
				// Saltar nombre (10 chars × 2)
				archivoRAF.skipBytes(20); 
				// Saltar identidad (20 chars × 2)
				archivoRAF.skipBytes(40); 

				// Leeo el tipo
				char[] tipoArray = new char[10];
				for (int i = 0; i < 10; i++) {
					tipoArray[i] = archivoRAF.readChar();
				}
				String tipoFichero = new String(tipoArray).trim();

				if (tipoFichero.equalsIgnoreCase(tipoLeido)) {
					existeTipo = true;
					contador++;
				}

				posicion += LONGITUD_REGISTRO;
			}

			// Mostrar el conteo PRIMERO
			if (existeTipo) {
				System.out.printf("Se han encontrado %d %ss.%n", contador, tipoLeido);
			} else {
				System.out.printf("No existen %s en el fichero.%n", tipoLeido);
				// Si no existe el tipo se termina el programa
				return; 
			}

			// Recorrer archivo registro por registro para sacar los datos de cada personaje del tipo dado
			posicion = 0;
			while (posicion < archivoRAF.length()) {
				archivoRAF.seek(posicion);

				// Saltar id
				archivoRAF.skipBytes(4);

				// Leer DNI
				char[] dniArray = new char[9];
				for (int i = 0; i < 9; i++) {
					dniArray[i] = archivoRAF.readChar();
				}
				String dni = new String(dniArray).trim();

				// Leer nombre
				char[] nombreArray = new char[10];
				for (int i = 0; i < 10; i++) {
					nombreArray[i] = archivoRAF.readChar();
				}
				String nombre = new String(nombreArray).trim();

				// Leer identidad secreta
				char[] identidadArray = new char[20];
				for (int i = 0; i < 20; i++) {
					identidadArray[i] = archivoRAF.readChar();
				}
				String identidad = new String(identidadArray).trim();

				// Leer tipo
				char[] tipoArray = new char[10];
				for (int i = 0; i < 10; i++) {
					tipoArray[i] = archivoRAF.readChar();
				}
				String tipoFichero = new String(tipoArray).trim();

				// Leer peso y altura
				int peso = archivoRAF.readInt();
				int altura = archivoRAF.readInt();

				// Comprobar si coincide el tipo
				if (tipoFichero.equalsIgnoreCase(tipoLeido)) {
					// Mostrar datos del personaje
					System.out.printf("Personaje [dni=%-9s, nombre=%-10s, identidad=%-20s, tipo=%-10s, peso=%d, altura=%d]%n", 
			                  dni, nombre, identidad, tipoFichero, peso, altura);
				}

				// siguiente registro
				posicion += LONGITUD_REGISTRO;
			}

		} catch (FileNotFoundException fnf) {
			System.out.println("Archivo no encontrado: " + fnf.getMessage());
		} catch (IOException ioe) {
			System.out.println("Excepción E/S: " + ioe.getMessage());
		}
	}

}
