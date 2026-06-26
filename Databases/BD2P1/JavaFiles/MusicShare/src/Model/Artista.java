package Model;

public class Artista {
	private int id_artista;
	
	private String nombre_artista;
	
	private int edad_artista;
	
	private String genero_artista;
	
	public int getId_artista() {
		return id_artista;
	}
	
	public String getNombre_artista() {
		return nombre_artista;
	}
	
	public String getGenero_artista() {
		return genero_artista;
	}
	
	public int getEdad_artista() {
		return edad_artista;
	}
	
	public Artista(int id_artista, String nombre_artista, int edad_artista, String genero_artista) {
		this.id_artista = id_artista;
		this.nombre_artista = nombre_artista;
		this.edad_artista = edad_artista;
		this.genero_artista = genero_artista;
	}

}
