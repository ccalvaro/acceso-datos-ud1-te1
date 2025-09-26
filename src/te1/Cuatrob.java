/*
 * b). Desde la editorial quieren tener controlado el peso de sus personajes, ya que últimamente han hecho 
 * algún exceso que otro. Realiza un programa en java que te permita modificar los datos de un personaje. 
 * El programa recibe desde la línea de comandos el dni y el peso del último mes. Si el personaje no existe 
 * devolverá un mensaje de error, sino mostrará en la consola el nombre del personaje y cuantos kilos ha 
 * engordado, adelgazado o si se mantiene en su peso. (1,5 puntos)*/

// Para hacer este ejercicio he usado la clase auxiliar Consola como en las tareas de aprendizaje

package te1;

import java.io.File;
import java.io.RandomAccessFile;

import java.io.FileNotFoundException;
import java.io.IOException;

public class Cuatrob {

	public static void main(String[] args) {

		// longitud de cada registro
		final int LONGITUD_REGISTRO = 110;

		// Creo el objeto file con la ruta del archivo para leer
		File archivoSH = new File("resources" + File.separator + "files" + File.separator + "Marvel.dat");

		// variables para manejar los datos
		String dni;
		int pesoLeido;
		int pesoAnterior;
		int posicion = 0;
		boolean encontrado = false;

		try (RandomAccessFile archivoRAF = new RandomAccessFile(archivoSH, "rw")) {

			System.out.println("Introduzca el DNI (con letra) del personaje para control de peso: ");
			dni = Consola.leerString();

			System.out.println("Introduzca su peso actual: ");
			pesoLeido = Consola.leerEntero();

			// Recorrer archivo registro por registro
			while (posicion < archivoRAF.length() && !encontrado) {
				archivoRAF.seek(posicion);

				// Saltar id
				archivoRAF.skipBytes(4);

				// Leer DNI del registro actual
				char[] dniArray = new char[9];
				for (int i = 0; i < 9; i++) {
					dniArray[i] = archivoRAF.readChar();
				}
				String dniFichero = new String(dniArray).trim();

				// Comprobar si coincide el dni
				if (dniFichero.equals(dni)) {
					encontrado = true;
					// Leo el nombre
					char[] nombreArray = new char[10];
					for (int i = 0; i < 10; i++) {
						nombreArray[i] = archivoRAF.readChar();
					}
					String nombre = new String(nombreArray).trim();
					// Salto la identidad
					archivoRAF.skipBytes(40);
					
					// Salto el tipo
					archivoRAF.skipBytes(20);
					
					// Leo el peso
					pesoAnterior = archivoRAF.readInt();
					
					if (pesoAnterior == pesoLeido) {
						System.out.printf("%s se mantiene en su peso anterior.", nombre);
					} else if (pesoLeido > pesoAnterior) {
						int engorda = pesoLeido - pesoAnterior;
						System.out.printf("%s ha engordado %d kilos", nombre, engorda);
						
						// Actualizo registro del super heroe con el nuevo peso
						archivoRAF.seek(posicion + 102);
						archivoRAF.writeInt(pesoLeido);
					} else if (pesoLeido < pesoAnterior) {
						int adelgaza = pesoAnterior - pesoLeido;
						System.out.printf("%s ha adelgazado %d kilos", nombre, adelgaza);
						
						// Actualizo registro del super heroe con el nuevo peso
						archivoRAF.seek(posicion + 102);
						archivoRAF.writeInt(pesoLeido);
					}
				} else {
					// Ir al siguiente registro
					posicion += LONGITUD_REGISTRO;
				}
			}

			if (!encontrado) {
				System.out.println("No hemos encontrado al personaje. Vuelve a intentarlo con otro DNI.");
			}

		} catch (FileNotFoundException fnf) {
			System.out.println("Archivo no encontrado: " + fnf.getMessage());
		} catch (IOException ioe) {
			System.out.println("Excepcioun E/S: " + ioe.getMessage());
		}
	}
}
