package desafios;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class LecturaEscritruaArchivos {
	private static final String NOMBRE_ARCHIVO ="datos.txt";
	
	public static void main (String[] args) {
		System.out.println("Lectura y escritura de archivos");
		
		escribirArchivo();
		
		leerArchivo();
	}
	
	public static void escribirArchivo() {
		System.out.println("Escribiendo el archivo"+NOMBRE_ARCHIVO+"...");
		try(FileWriter escritor = new FileWriter(NOMBRE_ARCHIVO)){
			escritor.write("Esta es la primera linea que escribimos");
			escritor.write("Y esta es la segunda linea de datos para el desafio");
			
			System.out.println("Escritura completada con exito");
		}catch(IOException e) {
			System.err.println("Ocurrio un error al escribir el archivo: "+ e.getMessage());	
		}
	}
	public static void leerArchivo() {
		System.out.println("Leyendo el archivo: " + NOMBRE_ARCHIVO+"...");
		
		try {
			File archivo = new File(NOMBRE_ARCHIVO);
			
			try (Scanner lector = new Scanner(archivo)){
				
				System.out.println("---Contenido del archivo---");
				
				while (lector.hasNextLine()) {
					String linea = lector.nextLine();
					System.out.println("->"+ linea);
				}
				System.out.println("---Fin de la lectura---");
			}catch (java.io.FileNotFoundException e) {
				System.err.println("Error: el archivo no fue encontrado. Debes asegurarte de que exista: " +NOMBRE_ARCHIVO);
			}
		}catch (Exception e) {
			System.err.println("Ocurrio un error inesperado durante la lectura: "+e.getMessage());
		}
	}
}
