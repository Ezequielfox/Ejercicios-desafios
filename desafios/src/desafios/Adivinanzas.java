package desafios;

import java.util.Scanner;
import java.util.Random;

public class Adivinanzas {
	public static void main(String[]args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();
		
		int numeroSecreto = random.nextInt(100)+1;
		int intentoUsuario =0;
		int contadorIntentos =0;
		
		System.out.println("---¡Bienvenido al juego de Adivinanza!---");
		System.out.println("Se a generado el número secreto entre 1 y 100. ¿Puedes adivinarlo?");
		
		while (intentoUsuario != numeroSecreto) {
			
			System.out.print("Introduce tu intento: ");
			
			if (scanner.hasNextInt()){
			intentoUsuario = scanner.nextInt();
			contadorIntentos++;
			}else{
			System.out.println("¡Eso no es un numero valido! intentalo de nuevo.");
			scanner.next();
			continue;
		}
			
		if(intentoUsuario < numeroSecreto) {
			System.out.println("¡Incorrecto! El numero secreto es mayor que " + intentoUsuario + ".");
		}else if(intentoUsuario > numeroSecreto) {
			System.out.println("¡Incorrecto! El número secreto es menor que " + intentoUsuario +".");
		}
	}
		System.out.println("\n  ¡Felecidades!");
		System.out.println("¡Adivinaste el numero secreto es: "+numeroSecreto);
		System.out.println("Te tomó "+contadorIntentos+" intentos");
		
		scanner.close();
		}
	}