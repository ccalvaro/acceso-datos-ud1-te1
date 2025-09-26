/*
 * (Acceso Aleatorio: RandomAccessFile)
Desde la editorial Marvel te han contratado para hacer una aplicación que gestione los datos de sus superhéroes y supervillanos. 
Para almacenar la información han decidido utilizar ficheros de distintas clases.
a). Realiza un programa en java para guardar datos de personajes en un fichero aleatorio, dale el nombre Marvel.dat. 
Introduce la información de los personajes a partir de los arrays que se te proporcionan en la plataforma Moodle. 
Cuando termine de realizar la carga de datos deberá informar al usuario de que la carga se ha realizado satisfactoriamente o no. 
Los datos por cada personaje son: (1,5 puntos)

Id:			Numero Entero.
DNI: 			String [9].
Nombre: 		String[10].
Identidad secreta: 	String[20].
Tipo: 			String[10]
Peso: 			Numero Entero.
Altura: 		Numero Entero

SUPERHEROES
---------
	int [] ids= {1, 2, 3, 4, 5, 6, 7};
	String[] dnis= {"01010101A", "03030303C", "05050505E", "07070707G", "02020202B", "04040404D", "06060606F"};
	String[] noms= {"Spiderman", "Green Goblin", "Storm", "Wolverine", "Mystique", "IronMan", "Mandarin"};
	String[] identidades = {"Peter Parker", "Norman Osborn", "Ororo Munroe","James Howlett", "Raven Darkholme", "Tony Stark", "Zhang Tong"};
	String[] tipos = {"heroe","villano","heroe","heroe","villano","heroe","villano"};
	int[] pesos = {76,84,66,136,78,102,70};
	int[] alturas = {178,183,156,152,177,182,188};
	
	Calculo la longitud de cada registro:
	int id: 		4 bytes
	String dni:		2*9 = 18 bytes
	String noms		2*10 = 20 bytes
	String iden		2*20 = 40 bytes
	String tipo		2*10 = 20 bytes
	int pesos		4 bytes
	int alturas		4 bytes
	
	Total bytes :	110 bytes		

 * */

package te1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class Cuatroa {

	public static void main(String[] args) {

		// longitud de cada registro
		final int LONGITUD_REGISTRO = 110;

		// Creo el objeto file con la ruta del archivo para leer
		File archivoSH = new File("resources" + File.separator + "files" + File.separator + "Marvel.dat");

		// Me aseguro que al ejecutar este programa se genera siempre un archivo nuevo
		// limpio
		if (archivoSH.exists()) {
			archivoSH.delete();
		}

		// Arrays con los datos de los Super Heroes
		int[] ids = { 1, 2, 3, 4, 5, 6, 7 };
		String[] dnis = { "01010101A", "03030303C", "05050505E", "07070707G", "02020202B", "04040404D", "06060606F" };
		String[] noms = { "Spiderman", "Green Goblin", "Storm", "Wolverine", "Mystique", "IronMan", "Mandarin" };
		String[] identidades = { "Peter Parker", "Norman Osborn", "Ororo Munroe", "James Howlett", "Raven Darkholme",
				"Tony Stark", "Zhang Tong" };
		String[] tipos = { "heroe", "villano", "heroe", "heroe", "villano", "heroe", "villano" };
		int[] pesos = { 76, 84, 66, 136, 78, 102, 70 };
		int[] alturas = { 178, 183, 156, 152, 177, 182, 188 };

		// Declaro los StringBuffers para poder asignar longitud concreta
		StringBuffer dniBuffer = null;
		StringBuffer nomsBuffer = null;
		StringBuffer identBuffer = null;
		StringBuffer tiposBuffer = null;

		// variable para contar la cantidad de sh
		int cuantos = dnis.length;

		// posicion inicial en el archivo
		int posicion = 0;

		// Declaro fichero de acceso aleatorio

		try (RandomAccessFile archivoRAF = new RandomAccessFile(archivoSH, "rw")) {

			for (int i = 0; i < cuantos; i++) {

				// posición en el archivo según el número de vueltas del bucle
				posicion = i * LONGITUD_REGISTRO;
				archivoRAF.seek(posicion);

				System.out.println("Insertando personaje: " + noms[i]);

				// introducir id
				archivoRAF.writeInt(ids[i]);

				// introducir dni
				dniBuffer = new StringBuffer(dnis[i]);
				dniBuffer.setLength(9);
				archivoRAF.writeChars(dniBuffer.toString());

				// introducir apodo Super Heroe
				nomsBuffer = new StringBuffer(noms[i]);
				nomsBuffer.setLength(10);
				archivoRAF.writeChars(nomsBuffer.toString());

				// introducir nombre real del Super Heroe
				identBuffer = new StringBuffer(identidades[i]);
				identBuffer.setLength(20);
				archivoRAF.writeChars(identBuffer.toString());

				// introducir el tipo de Super Heroe
				tiposBuffer = new StringBuffer(tipos[i]);
				tiposBuffer.setLength(10);
				archivoRAF.writeChars(tiposBuffer.toString());

				// introducir el peso del Super Heroe
				archivoRAF.writeInt(pesos[i]);

				// introducir la altura del Super Heroe
				archivoRAF.writeInt(alturas[i]);

			}

			System.out.println("Todos los personajes han sido introducidos en el fichero Marvel.dat");

		} catch (FileNotFoundException fnf) {
			System.out.println("Archivo no encontrado: " + fnf.getMessage());
		} catch (IOException ioe) {
			System.out.println("Excepcion E/S: " + ioe.getMessage());
		}
	}

}
