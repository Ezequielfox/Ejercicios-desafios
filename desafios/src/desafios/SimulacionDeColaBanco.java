package desafios;

import java.util.LinkedList;
import java.util.Queue;

public class SimulacionDeColaBanco {
	public static void main (String[] args) {
		System.out.println("---Simulacion de banco---");
		
		Queue<Cliente> colaBanco = new LinkedList<>();
		
		int contadorCliente = 1;
		
		System.out.println("Llegan cliente a la cola");
		
		for(int i =0; i< 5; i++);
		Cliente nuevoCliente = new Cliente(contadorCliente++);
		colaBanco.offer(nuevoCliente);
		System.out.println("Llega a la cola: " + colaBanco.size() +")");
		
		System.out.println("El cajero atiende a los cliente");
		
		while (!colaBanco.isEmpty());{
			Cliente clienteSiendoAtendido = colaBanco.poll();
			
			System.out.println("Cajero atiende a: Cliente ID " +clienteSiendoAtendido.getId());
			clienteSiendoAtendido.setAtendido(true);
			
			System.out.println("--> Estado final:" +clienteSiendoAtendido.toString());
		}
		System.out.println("La cola ha sido vaciada. Fin de la simulacion.");
	}
}
