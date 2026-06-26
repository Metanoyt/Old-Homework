package View;

import java.sql.ResultSet;
import java.sql.SQLException;

import Control.ConexionMongoDB;
import Control.ConexionOracle;
import Model.SQL;

public class Test {
	


public static void main(String[] args) throws SQLException {
		SQL querry = new SQL();
		querry.MostrarCanciones();
	
		ConexionMongoDB conexion = new ConexionMongoDB();
		
		conexion.Insertar("Exelente lista de reproduccion con los clasicos de siempre");
		
		conexion.Eliminar("Exelente playlist");
		
		conexion.Actualizar("Exelente lista de reproduccion con los clasicos de siempre", "Exelente playlist");
		
		conexion.Mostrar();
	
	}

		


	
	

}
