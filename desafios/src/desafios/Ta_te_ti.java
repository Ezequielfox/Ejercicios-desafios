package desafios;

import java.util.Scanner;
import java.util.Arrays;

public class Ta_te_ti {
	
	// Paso 1: Crear un tablero de juego 3x3
	private static char[][] tablero = new char[3][3];	
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		char jugadorActual = 'X';
		boolean juegoTerminado = false;
		int movimientos = 0;
		
		System.out.println("--- Que inicie el juego de Ta-Te-Ti ---");
		inicializarTablero();
		
		while (!juegoTerminado) {
			// **CORRECCIÓN 1:** Llamar al método con ()
			mostrarTablero(); 
			// **CORRECCIÓN 2:** Variable con mayúscula
			System.out.println("Turno del jugador " + jugadorActual + "."); 
			
			// Paso 2: Pedir movimientos
			boolean movimientoValido = false;
			int fila = -1;
			int columna = -1;
			
			while (!movimientoValido) {
				System.out.print("Ingrese fila (1-3): ");
				if (scanner.hasNextInt()){
					// El usuario ingresa 1-3, se convierte a índice 0-2
					fila = scanner.nextInt() - 1; 
				} else {
					System.out.println("Entrada no válida. Por favor, usa números.");
					scanner.next(); // Limpiar entrada no válida
					continue;
				}
				
				// **CORRECCIÓN 3:** Punto en System.out.print
				System.out.print("Ingrese Columna (1-3): "); 
				if (scanner.hasNextInt()) {
					// El usuario ingresa 1-3, se convierte a índice 0-2
					columna = scanner.nextInt() - 1; 
				} else {
					System.out.println("Entrada no válida. Por favor, usa números.");
					scanner.next();
					continue;
				}
				
				// **CORRECCIÓN 7:** Nombre correcto del método
				if (esMovimientoLegal(fila, columna)) {
					// Si el movimiento es legal, lo registramos en el tablero
					tablero[fila][columna] = jugadorActual;
					movimientos++;
					// **CORRECCIÓN 4:** Variable con mayúscula
					movimientoValido = true; 
				} else {
					// **CORRECCIÓN 5:** Falta la 't'
					System.out.println("Ese movimiento es inválido (fuera de rango o casilla ocupada).");
				}
			}
			
			// Paso 3: Verificar ganador o empate
			if (verificarGanador(jugadorActual)) {
				mostrarTablero();
				System.out.println("\n🎉 ¡El jugador " + jugadorActual + " ha GANADO! 🎉");
				juegoTerminado = true;
			} else if (movimientos == 9) {
				mostrarTablero();
				System.out.println("\n🤝 Es un EMPATE. No quedan más movimientos por hacer. 🤝");
				juegoTerminado = true;
			} else {
				// Cambiar de jugador: 'X' cambia a 'O' y viceversa
				jugadorActual = (jugadorActual == 'X') ? 'O' : 'X'; 
			}
		} // Fin del bucle while
		
		scanner.close();
	}
	
	// Métodos auxiliares
	
	/** Inicializa el tablero con caracteres de espacio (' ') */
	public static void inicializarTablero() {
		for (char[] fila : tablero) {
			// **CORRECCIÓN 6:** Usar un espacio simple ' ' como valor vacío
			Arrays.fill(fila, ' '); 
		}
	}
	
	/** Dibuja el estado actual del tablero */
	public static void mostrarTablero() {
		// 		System.out.println("\n--- Tablero Actual ---");
		System.out.println("  1   2   3");
		System.out.println(" -----------");
		for (int i = 0; i < 3; i++) {
			System.out.print((i + 1) + " |"); // Imprime el número de fila
			for (int j = 0; j < 3; j++) {
				System.out.print(" " + tablero[i][j] + " |"); // Imprime el contenido de la celda
			}
			System.out.println();
			if (i < 2) {
				System.out.println(" -----------");
			}
		}
		System.out.println("--------------------");
	}
	
	/** Verifica que las coordenadas estén dentro del tablero y que la celda esté vacía */
	// **CORRECCIÓN 7:** Nombre correcto del método
	public static boolean esMovimientoLegal(int fila, int columna) { 
		if (fila < 0 || fila > 2 || columna < 0 || columna > 2) {
			return false; // Fuera de rango
		}
		// **CORRECCIÓN 6:** Compara con el carácter de espacio simple ' '
		return tablero[fila][columna] == ' '; 
	}
	
	/** Verifica si el jugador actual ha ganado */
	public static boolean verificarGanador(char simbolo) {
		for (int i = 0; i < 3; i++) {
			// Verifica filas
			if (tablero[i][0] == simbolo && tablero[i][1] == simbolo && tablero[i][2] == simbolo) {
				return true;
			}
			// Verifica columnas
			if (tablero[0][i] == simbolo && tablero[1][i] == simbolo && tablero[2][i] == simbolo) {
				return true;
			}
		}
		
		// Verifica diagonal principal (top-left a bottom-right)
		if (tablero[0][0] == simbolo && tablero[1][1] == simbolo && tablero[2][2] == simbolo) {
			return true;
		}
		
		// Verifica diagonal secundaria (top-right a bottom-left)
		if (tablero[0][2] == simbolo && tablero[1][1] == simbolo && tablero[2][0] == simbolo) {
			return true;
		}
		
		return false; 
	}
}
