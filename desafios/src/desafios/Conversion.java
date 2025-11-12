package desafios;

import java.util.Scanner;

public class Conversion {
	public static void main(String[]args) {
		Scanner scanner = new Scanner(System.in);		
	
	int opcion;
	double valorIngresado;
	double resultado; 
	
	
	final double TASA_EURO_A_DOLAR =1.07;
	
	System.out.println("Conversar el dinero");
	
	System.out.println("\nSelecione el tipo de conversion que quieres hacer");
	System.out.println("1. Temperatura: Celcius (°C) a Fahreneit (°F)");
	System.out.println("2. Moneda: Euros (€) a dólares ($)");
	System.out.println("Ingrese su opcion que desees");
	
	if (!scanner.hasNextInt()){
		System.out.println("ERROR:Opción de menú no válida.");
		scanner.close();
		return;
	}
	opcion = scanner.nextInt();
	
	System.out.println("----------------------");
	
	switch (opcion) {
	case 1:
		System.out.println("Ingrese la termperatura en Celsius (°C):");
		if (!scanner.hasNextDouble()) {
			System.out.println("Error: valor de temperatura no válido.");
			break;
		}
		valorIngresado = scanner.nextDouble();
		
		resultado =(valorIngresado * 9/5) +32;
		
		System.out.printf("\nResultado: %.2f °C equivalen a %.2f °F%n",
				valorIngresado, resultado);
		break;
		
	case 2:
		
		System.out.println("Ingrese la cantidad de Euro(€):");
		if (!scanner.hasNextDouble()) {
			System.out.println("Error: Valor de moneda no válido.");
			break;
			}
		valorIngresado = scanner.nextDouble();
		
		resultado = valorIngresado *TASA_EURO_A_DOLAR;
		
		System.out.printf("\nResultado: %.2f € equivalen a %.2f $(con tasa %.2f)%n",
				valorIngresado, resultado, TASA_EURO_A_DOLAR);
		break;
		
		default:
			System.out.println("Opcion no reconocida. Por favor, reinicie e ingrese 1 o 2.");
			break;
	}
	scanner.close();
	
	}
}