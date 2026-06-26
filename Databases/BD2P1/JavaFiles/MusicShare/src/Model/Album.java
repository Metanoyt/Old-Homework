package Model;

public class Album {
	private int id_album;
	
	private String nombre_album;
	
	private String fecha_de_salida;
	
	private Artista id_creador;
	
	public int getId_album() {
		return id_album;
	}
	
	public String getNombre_album() {
		return nombre_album;
	}
	
	public String getfecha_de_salida() {
		return fecha_de_salida;
	}
	
	public Artista getId_creador() {
		return id_creador;
	}
	
	public Album(int id_album, String nombre_album, String fecha_de_salida, Artista id_creador) {
		this.id_album = id_album;
		this.nombre_album = nombre_album;
		this.fecha_de_salida = fecha_de_salida;
		this.id_creador = id_creador;
	}

}
