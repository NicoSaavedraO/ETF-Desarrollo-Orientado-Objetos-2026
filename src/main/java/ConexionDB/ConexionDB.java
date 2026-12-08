package ConexionDB;

import dao.PersistenciaException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/ecoprint_db?useSSL=false&serverTimezone=America/Santiago&allowPublicKeyRetrieval=true";    private static final String USUARIO="alumno_java";
    private static final String CLAVE="CambiarEstaClave2026!";
    private ConexionDB(){}
    /** Driver JDBC de Maven: DriverManager abre la conexión a MySQL. */
    public static Connection abrir() throws PersistenciaException {
        try{return DriverManager.getConnection(URL,USUARIO,CLAVE);}
        catch(SQLException e){throw new PersistenciaException("No fue posible conectarse a la base de datos.",e);}
    }
    /** Disponible para cierre explícito; el DAO utiliza try-with-resources. */
    public static void cerrar(Connection conexion) throws PersistenciaException {
        if(conexion!=null)try{conexion.close();}
        catch(SQLException e){throw new PersistenciaException("No fue posible cerrar la conexión.",e);}
    }

}
