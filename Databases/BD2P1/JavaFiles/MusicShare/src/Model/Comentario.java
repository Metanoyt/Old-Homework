	package Model;

public class Comentario {
	private int id_comentario;
	
	private String contenido_comentario;
	
	private Usuario creador_comentario;
	
	private Lista_de_reproduccion id_lista_hogar;
	
	public int getId_comentario() {
		return id_comentario;
	}
	
	public String getContenido_comentario() {
		return contenido_comentario;
	}
	
	public Usuario getCreador_comentario() {
		return creador_comentario;
	}
	
	public Lista_de_reproduccion getId_lista_hogar() {
		return id_lista_hogar;
	}
	
	public Comentario(int id_comentario, String contenido_comentario, Usuario creador_comentario, Lista_de_reproduccion id_lista_hogar) {
		this.id_comentario = id_comentario;
		this.contenido_comentario = contenido_comentario;
		this.creador_comentario = creador_comentario;
		this.id_lista_hogar = id_lista_hogar;
	}

}
