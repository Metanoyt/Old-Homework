package Control;

import java.net.UnknownHostException;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.mongodb.BasicDBObject;
import com.mongodb.DB;
import com.mongodb.DBCollection;
import com.mongodb.DBCursor;
import com.mongodb.Mongo;
import com.mongodb.MongoClient;
 
public class ConexionMongoDB {
	DB BaseDatos;
	DBCollection coleccion;
	BasicDBObject document = new BasicDBObject(); 
	
	public ConexionMongoDB(){
		try {
			Mongo mongo = new Mongo("localhost",27017);
			BaseDatos = mongo.getDB("BasesII");
			coleccion = BaseDatos.getCollection("Comentario");
			System.out.println("Conexion realizada");
		} catch (UnknownHostException e) {
			Logger.getLogger(ConexionMongoDB.class.getName()).log(Level.SEVERE, null, e);
			
		}
	}
	
	public void Insertar(String Comentario) {
		document.put("Comentario", Comentario);
		coleccion.insert(document);
	}
	
	public void Mostrar() {
		DBCursor cursor = coleccion.find();
		while(cursor.hasNext()) {
			System.out.println(cursor.next());
		}
	}
	
	public boolean Actualizar(String ComentarioViejo, String ComentarioNuevo) {
		document.put("Comentario", ComentarioViejo);
		BasicDBObject documentoNuevo = new BasicDBObject();
		documentoNuevo.put("Comentario", ComentarioNuevo);
		coleccion.findAndModify(document, documentoNuevo);
		return true;
	}
	
	public boolean Eliminar(String Comentario) {
		document.put("Comentario", Comentario);
		coleccion.remove(document);
		System.out.println("Comentario Eliminado");
		return true;
	}
	
	
	
}