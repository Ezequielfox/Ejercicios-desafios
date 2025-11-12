package desafios;

import java.util.Random;

public class GeneradorContraseñas {
	public static void main(String[] args) {
		System.out.println("Vayamos a crear una contraseña segura para ti");
		String minusculas = "abcdefghijklmnopqrstuvwxyz";
		String mayusculas = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String numeros = "0134567889";
		String simbolos ="!@#$%^&*()-_+=<>?";
		
		int longitudcontraseña = 14;
		
		String todosCaracters = minusculas+mayusculas+numeros+simbolos;
		
		Random random = new Random();
		
		StringBuilder contraseña = new StringBuilder();
		
		System.out.println("Se esta generando su contraseña"+longitudcontraseña+"caracters");
		
		for (int i = 0; i<longitudcontraseña; i++) {
			int indiceAleatorio = random.nextInt(todosCaracters.length());
			
			char caractersAleatorio = todosCaracters.charAt(indiceAleatorio);
			
			contraseña.append(caractersAleatorio);
		}
		System.out.println("---------------");
		System.out.println("Tu nueva contrseña es "+contraseña.toString()+" Que los disfrute");
		
	}
}
