package desafios;
import java.util.Scanner;

public class Calculadora {	 
	 
	public static double sumar(double num1, double num2) {
		return num1 + num2;
	}
	
	public static double resta(double num1, double num2){
		return num1 - num2;
	}
	
	public static double multiplicacion(double num1, double num2){
		return num1 * num2;
	}
	
	public static double division(double num1, double num2){
		// Manejo de división por cero
		if (num2 == 0) {
			System.out.println("Error: No se puede dividir por cero.");
			// Devuelve un valor que indica que el resultado no es un número
			return Double.NaN; 
		}
		return num1 / num2;
	}
	
	public static void main(String []args) {
		Scanner scanner = new Scanner(System.in);
		double numero1, numero2;
		int opcion;
		double resultado = 0;
		boolean operacionesValidas = true;
		
		System.out.println("--- Desafío 1: Calculadora Básica ---"); // Título para mejor presentación
		
		// 1. Pedir dos números
		System.out.print("Ingrese el primer numero: ");
		numero1 = scanner.nextDouble();
		
		System.out.print("Ingrese el segundo numero: ");
		numero2 = scanner.nextDouble();
		
		// 2. Seleccionar operación
		System.out.println("\nElija la operacion a realizar:");
		System.out.println("1 Suma (+)");
		System.out.println("2 Resta (-)");
		System.out.println("3 Multiplicacion (*)");
		System.out.println("4 Division (/)");
		System.out.print("Opción: ");
		opcion = scanner.nextInt();
		
		// 3. Realizar la operación
		switch (opcion) {
			case 1:
				resultado = sumar(numero1, numero2);
				break;
			case 2:
				resultado = resta(numero1, numero2);
				break;
			case 3:
				resultado = multiplicacion(numero1, numero2);
				break;
			case 4:
				resultado = division(numero1, numero2);
				break;
			default:
				System.out.println("\n¡Error! Acción no válida (opción fuera de 1-4).");
				operacionesValidas = false;
				break;
		}
		
		// 4. Mostrar el resultado
		System.out.println("---------------------------------");
		
		// Corregimos el error del punto y coma (;)
		// El resultado solo se imprime si la operación fue válida Y no es NaN (como en la división por cero)
		if (operacionesValidas && !Double.isNaN(resultado)) { 
			System.out.println("El resultado de la operacion es: " + resultado);
		}
		
		// Cierra el scanner para evitar advertencias y liberar recursos
		scanner.close(); 
	}
}