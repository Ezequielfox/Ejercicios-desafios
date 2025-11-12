package desafios;

import java.util.Scanner;

public class Validacion {
	
	public static boolean validarLuhn(String numero) {
		String soloDigitos = numero.replaceAll("[^0-9]","");
		if (soloDigitos.length()<=1) {
			return false;
		}
		int suma =0;
		boolean esDoble = false;
		for (int i= soloDigitos.length()- 1; i>=0; i--) {
			int digito =Character.getNumericValue(soloDigitos.charAt(i));
			
			if(esDoble) {
				digito *=2;
				if (digito >9) {
					digito =digito -9;
				}
			}
			suma += digito;
			
			esDoble = !esDoble;
		}
		return (suma % 10 ==0);
	}
	public static void main(String[]args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("---Desafio 4: validador de Tarjeta de crédito (Luhn)");
		System.out.print("Ingrese el número de la tarjeta de crédito: ");
		String numeroTarjeta = scanner.nextLine();
		
		boolean esValido = validarLuhn(numeroTarjeta);
		
		System.out.println ("-------------------------");
		if (esValido) {
			System.out.println("Es valido");
		}else {
			System.out.println("No es vaido");
		}
		System.out.println("----------------------------");
		scanner.close();
	}
}
