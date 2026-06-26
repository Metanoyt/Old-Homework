package Model;

public class Lista_de_reproduccion {
	private int id_lista_de_reproduccion;
	
	private String nombre_lista_de_reproduccion;
	
	private int puntuacion_lista_de_reproduccion;
	
	private Usuario creador_lista_de_reproduccion;
	
	public int getId_lista_de_reproduccion() {
		return id_lista_de_reproduccion;
	}
	
	public String getNombre_lista_de_reproduccion() {
		return nombre_lista_de_reproduccion;
	}
	
	public int getPuntuacion_lista_de_reproduccion() {
		return puntuacion_lista_de_reproduccion;
	}
	
	public Usuario getCreador_lista_de_reproduccion() {
		return creador_lista_de_reproduccion;
	}
	
	public void Votar(int voto) {
		this.puntuacion_lista_de_reproduccion = puntuacion_lista_de_reproduccion + voto;
	}
	
	//public void agregarCancion(Cancion id_cancion) {
	//	 id_cancion = id_cancion;
	//}

	//public void borrarCancion(int Id_cancion) return id_cancion this.id_lista_de_reproduccion
	
	
	public Lista_de_reproduccion(int id_lista_de_reproduccion, String nombre_lista_de_reproduccion, int puntuacion_lista_de_reproduccion, Usuario creador_lista_de_reproduccion) {
		this.id_lista_de_reproduccion = id_lista_de_reproduccion;
		this.nombre_lista_de_reproduccion = nombre_lista_de_reproduccion;
		this.puntuacion_lista_de_reproduccion = puntuacion_lista_de_reproduccion;
		this.creador_lista_de_reproduccion = creador_lista_de_reproduccion;
	}

}