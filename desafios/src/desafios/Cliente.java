package desafios;

public class Cliente {
	private int id;
	private boolean atendido;
	
	
	public Cliente (int id) {
		this.id = id;
		this.atendido = false;
	}
	
	public int getId() {
		return id;
	}
	public boolean estaAtendido() {
		return atendido;
	}
	
	public void setAtendido(boolean atendido) {
		this.atendido = atendido;
	}
	
	public String toString() {
		return "Cleinte ID: "+ id + "(Atendido:" + (atendido ? "Sí" : "No") + ")";
	}
}
