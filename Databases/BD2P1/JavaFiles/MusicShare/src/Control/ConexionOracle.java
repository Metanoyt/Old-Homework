package Control;

import java.sql.*;


public class ConexionOracle {
	static String user= "SYSTEM";
	static String pass= "ABC123xyz";
	static String url= "jdbc:oracle:thin:@192.168.0.13:1521:tecoracle";
	
	ResultSet resultado = null;
	
	Connection conexion;
	
	public ConexionOracle(){
		try
		{
			Class.forName("oracle.jdbc.driver.OracleDriver");
		}
		catch(ClassNotFoundException ex) 
		{
			System.out.println(ex.getMessage());
		}
		try
		{
			conexion = DriverManager.getConnection(url,user,pass);
		}
		catch(Exception e)
		{
			System.out.println("Error de conexion del driver: "+e.getMessage());
		}
	}

	public Connection getConexion()
	{
		return conexion;
	}
	
	public void cerrarConexion()
	{
		try 
		{
			conexion.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	public void ejecutarConsulta( String consulta )
	{
		try
		{
			resultado = conexion.createStatement().executeQuery( consulta );
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	public int actualizarConsulta( String consulta )
	{
		try
		{
			conexion.createStatement().executeUpdate( consulta );			
		}
		catch( SQLException e )
		{
			e.printStackTrace();
		}
		
		return 0;
	}
	
	public ResultSet getResultado()
	{
		return resultado;
	}
}