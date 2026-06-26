package Model;

public class Usuario {
	private int id_usuario;
	
	private String nick_usuario;
	
	private String genero_usuario;

	public int getId_usuario() {
		return id_usuario;
	}
	
	public String getNick_usuario() {
		return nick_usuario;
	}
	
	public String getGenero_usuario() {
		return genero_usuario;
	}
	
	public Usuario(int id_usuario, String nick_usuario, String genero_usuario) {
		this.id_usuario = id_usuario;
		this.nick_usuario = nick_usuario;
		this.genero_usuario = genero_usuario;
	}
}
