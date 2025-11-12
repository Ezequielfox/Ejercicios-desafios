package desafios;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class Ahorcado {
	
	private static final String[] PALABRAS = {"rarity", "pinki", "sonic", "pinkie", "pie", "Rarity"};
	private static final int INTENTOS_MAXIMOS = 6;
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("--- Juguemos al Ahorcado ---");
		
		String palabraSecreta = generarPalabraAleatoria();
		
		char[] palabraAdivinada = new char[palabraSecreta.length()];
		Arrays.fill(palabraAdivinada, '_');
		
		Set<Character> letrasUsadas = new HashSet<>();
		int intentoRestantes = INTENTOS_MAXIMOS;
		boolean juegoTerminado = false;
		
		while (!juegoTerminado) {
			mostrarEstado(palabraAdivinada, letrasUsadas, intentoRestantes);
			
			System.out.print("Introduce una letra o intenta adivinar la palabra: ");
			String entrada = scanner.nextLine().toLowerCase();
			
			if (entrada.length() == 1) {
				char letra = entrada.charAt(0);
				
				if (letrasUsadas.contains(letra)) {
					System.out.println("Ya intentaste con la letra '" + letra + "'.");
					continue;
				}
				letrasUsadas.add(letra);
				
				if (verificarLetra(palabraSecreta, palabraAdivinada, letra)) {
					System.out.println("¡Acierto! La letra '" + letra + "' está en la palabra.");
				} else {
					intentoRestantes--;
					System.out.println("¡Fallaste! La letra '" + letra + "' NO está en la palabra.");	
				}
			} else if (entrada.length() > 1) {
				if (entrada.equals(palabraSecreta)) {
					palabraAdivinada = palabraSecreta.toCharArray();
					juegoTerminado = true;
				} else {
					intentoRestantes--;
					System.out.println("¡Fallaste! Esa no es la palabra secreta. Pierdes un intento.");
				}
			} else {
				System.out.println("Entrada no válida. Inténtalo de nuevo.");
			}
			
			if(String.valueOf(palabraAdivinada).equals(palabraSecreta)) {
				juegoTerminado = true;
			}
			
			if (intentoRestantes <= 0) {
				juegoTerminado = true;
			}			
		}
		
		System.out.println("\n----------------- FIN DEL JUEGO -----------------");
		mostrarEstado(palabraAdivinada, letrasUsadas, intentoRestantes);
		
		if (intentoRestantes > 0) {
			System.out.println("🎉 ¡FELICITACIONES! Has adivinado la palabra: " + palabraSecreta + " 🎉");
		} else {
			System.out.println("💀 ¡Ahorcado! Perdiste. La palabra secreta era: " + palabraSecreta + " 💀");
		}
		
		scanner.close();
	}
	
	/**
	 */
	public static String generarPalabraAleatoria() { 
		Random random = new Random();
		// CORRECCIÓN 4: PALABRAS.length en lugar de PALABAS.length
		int indice = random.nextInt(PALABRAS.length); 
		return PALABRAS[indice];
	}
	
	/**
	 */
	public static boolean verificarLetra(String secreta, char[] adivinada, char letra) {
		boolean acierto = false;
		for (int i = 0; i < secreta.length(); i++) {
			if (secreta.charAt(i) == letra) {
				adivinada[i] = letra;
				acierto = true;
			}
		}
		return acierto;
	}
	
	/**
	 */
	public static void mostrarEstado (char[] palabraAdivinada, Set<Character> letrasUsadas, int intentosRestantes) {
		System.out.println("\n-----------------");
		System.out.println("Palabra: " + String.valueOf(palabraAdivinada)); // Muestra la palabra con guiones
		System.out.println("Intentos restantes: " + intentosRestantes);
		// CORRECCIÓN 6: Agregar el signo de concatenación +
		System.out.println("Letras usadas: " + letrasUsadas.toString());
		
		System.out.println(dibujarAhorcado(intentosRestantes));
	}
	
	/**
	 */
	public static String dibujarAhorcado(int intentos) { 
		switch (intentos) {
		case 6: return "\n|---\n| \n| \n| \n|____";
		case 5: return "\n|---\n| O\n| \n| \n|____";
		case 4: return "\n|---\n| O\n| |\n| \n|____";
		case 3: return "\n|---\n| O\n|/|\n| \n|____";
		case 2: return "\n|---\n| O\n|/|\\\n| \n|____";
		case 1: return "\n|---\n| O\n|/|\\\n|/\n|____";
		case 0: return "\n|---\n| O\n|/|\\\n|/ \\\n|____";
		default: return "";
		}
	}
}
