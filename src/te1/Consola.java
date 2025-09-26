/*
 * Clase auxiliar para para introducir datos por teclado
 * */

package te1;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.BufferedInputStream;

import java.io.IOException;

public class Consola {
	
	// BufferedReader para reutilizar
	private static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
	
	// BufferedInputStream para leer characters
	private static BufferedInputStream entradaChar = new BufferedInputStream(System.in);
	
	public static byte leerByte() throws IOException {
		byte leido = Byte.valueOf(entrada.readLine());
		return leido;
	}
	
	public static short leerShort() throws IOException {
		short leido = Short.valueOf(entrada.readLine());
		return leido;
	}
	
	public static int leerEntero() throws IOException {
		int leido = Integer.valueOf(entrada.readLine());
		return leido;
	}
	
	public static long leerLong() throws IOException {
		long leido = Long.valueOf(entrada.readLine());
		return leido;
	}
	
	public static float leerFloat() throws IOException {
		float leido = Float.valueOf(entrada.readLine());
		return leido;
	}
	
	public static double leerDouble() throws IOException {
		double leido = Double.valueOf(entrada.readLine());
		return leido;
	}
	
	public static String leerString() throws IOException {
		String leido = String.valueOf(entrada.readLine());
		return leido;
	}
	
	public static char leerCaracter() throws IOException {
		return (char) (entradaChar.read());
	}

}
