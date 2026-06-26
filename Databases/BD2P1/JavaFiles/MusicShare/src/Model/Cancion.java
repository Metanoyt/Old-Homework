package Model;

public class Cancion {
	private final int id_cancion;
	
	private String nombre_cancion;
	
	private int duracion_cancion;

	private Album id_album_hogar;
	
	public int getId_cancion() {
		return id_cancion;
	}
	
	public String getNombre_cancion() {
		return nombre_cancion;
	}
	
	public int getDuracion_cancion() {
		return duracion_cancion;
	}
	
	public Album getId_album_hogar() {
		return id_album_hogar;
	}
	
	public String CalcularMinutos(int duracion_cancion) {
		int minutos = duracion_cancion/60;
		int segundos = duracion_cancion-minutos*60;
		String result = Integer.toString(minutos) + ":" + Integer.toString(segundos);
		return result;
	}
	
	public Cancion(int n_id_cancion, String n_nombre_cancion, int n_duracion_cancion, Album id_album_hogar) {
		this.id_cancion = n_id_cancion;
		this.nombre_cancion = n_nombre_cancion;
		this.duracion_cancion = n_duracion_cancion;
		this.id_album_hogar=id_album_hogar;
	}

}