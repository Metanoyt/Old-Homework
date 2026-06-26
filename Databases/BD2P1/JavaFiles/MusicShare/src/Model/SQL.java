package Model;
import java.sql.SQLException;

import Control.ConexionOracle;

public class SQL {
	ConexionOracle iniciar = new ConexionOracle();
	
	public void MostrarCanciones() {
		iniciar.getConexion();
		iniciar.ejecutarConsulta( "SELECT * FROM cancion");
		try {
			int id_usuario;
			String nick_usuario;
			String genero_usuario;
			while (iniciar.getResultado().next()) {
				nick_usuario = iniciar.getResultado().getString(1);
				genero_usuario = iniciar.getResultado().getString(2);
				id_usuario = iniciar.getResultado().getInt(3);
			System.out.println(nick_usuario + "\t" + genero_usuario + "\t" + id_usuario);
		}
			
		}
		catch(SQLException e){
			System.out.println("Error");
			e.printStackTrace();
		}
		iniciar.cerrarConexion();
		return;
	}
	
	public void MostrarListas_de_Reproduccion() {
		iniciar.getConexion();
		iniciar.ejecutarConsulta("SELECT * FROM lista_de_reproduccion");
		try {
			int id_lista_de_reproduccion;
			String nombre_lista_de_reproduccion;
			int puntuacion_lista_de_reproduccion;
			int creador_lista_de_reproduccion;
			while (iniciar.getResultado().next()) {
				nombre_lista_de_reproduccion = iniciar.getResultado().getString(1);
				id_lista_de_reproduccion = iniciar.getResultado().getInt(2);
				puntuacion_lista_de_reproduccion = iniciar.getResultado().getInt(3);
				creador_lista_de_reproduccion = iniciar.getResultado().getInt(4);
			System.out.println(nombre_lista_de_reproduccion + "\t" + id_lista_de_reproduccion + "\t" + puntuacion_lista_de_reproduccion + "\t" + creador_lista_de_reproduccion);
		}
			
		}
		catch(SQLException e){
			System.out.println("Error");
			e.printStackTrace();
		}
		iniciar.cerrarConexion();
		return;
	}

	public void Agregar_Cancion_a_lista_de_reproduccion(int id_lista, int id_cancion){
		iniciar.getConexion();
		String consulta="EXECUTE agregar_cancion_a_lista("+ Integer.toString(id_lista) +","+ Integer.toString(id_cancion) + ");";

		iniciar.ejecutarConsulta(consulta);
		iniciar.cerrarConexion();
		return;
	}

	public void Borrar_Cancion_a_lista_de_reproduccion(int id_lista, int id_cancion){
		iniciar.getConexion();
		String consulta="EXECUTE borrar_cancion_a_lista("+ Integer.toString(id_lista) +","+ Integer.toString(id_cancion) +");";
		iniciar.ejecutarConsulta(consulta);
		iniciar.cerrarConexion();
		return;
	}

	public void crear_lista_de_reproduccion(String nombreListaNueva, int id_usuario){
		iniciar.getConexion();
		String consulta="EXECUTE crear_lista_de_reproduccion("+nombreListaNueva +","+Integer.toString(id_usuario)+");";
		iniciar.ejecutarConsulta(consulta);
		iniciar.cerrarConexion();
		return;
	}

	public void Mostrar_cancinoes_en_Lista_de_Reproduccion(int id_lista) {
		iniciar.getConexion();
		String consulta1 = "var cursorCanciones REFCURSOR;";
		String consulta2="EXECUTE mostrar_canciones_en_lista("+Integer.toString(id_lista)+",:cursorCanciones);";
		iniciar.ejecutarConsulta(consulta1);
		iniciar.ejecutarConsulta(consulta2);
		try {
			String nombre_cancion;
			while (iniciar.getResultado().next()) {
				nombre_cancion = iniciar.getResultado().getString(1);
				System.out.println(nombre_cancion);
			}
		}
		catch(SQLException e){
			System.out.println("Error");
			e.printStackTrace();
		}
		iniciar.cerrarConexion();
		return;
	}
	public void Mostrar_cancinoes_fuera_de_Lista_de_Reproduccion(int id_lista) {
		iniciar.getConexion();
		String consulta1 = "var cursorCanciones REFCURSOR;";
		String consulta2="EXECUTE mostrar_canciones_no_en_lista("+Integer.toString(id_lista)+",:cursorCanciones);";
		iniciar.ejecutarConsulta(consulta1);
		iniciar.ejecutarConsulta(consulta2);
		try {
			String nombre_cancion;
			while (iniciar.getResultado().next()) {
				nombre_cancion = iniciar.getResultado().getString(1);
				System.out.println(nombre_cancion);
			}
		}
		catch(SQLException e){
			System.out.println("Error");
			e.printStackTrace();
		}
		iniciar.cerrarConexion();
		return;
	}
	
		
}
