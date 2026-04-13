package datos;

import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Conexion {

    //== CONFIGURACIÓN DE LA BASE DE DATOS ==
    // Se agregan parámetros de zona horaria y seguridad
    private static final String JDBC_URL =
            "jdbc:mysql://localhost:3306/ejercicio_equipos?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASSWORD = "admin123";
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";

    // El dataSource es el objeto que administrará el pool o grupo de conexiones
    private static BasicDataSource dataSource;

    // == MÉTODOS DE GESTIÓN DEL POOL ==

    /*  == getDataSource ==
    * Configura y retorna el Pool de conexiones dataSource.
    * Si ya existe, no lo vuelve a crear.
    */
    public static DataSource getDataSource() {
        if (dataSource == null) {
            dataSource = new BasicDataSource();
            dataSource.setUrl(JDBC_URL);
            dataSource.setUsername(JDBC_USER);
            dataSource.setPassword(JDBC_PASSWORD);
            dataSource.setDriverClassName(JDBC_DRIVER);

            // Ajustes de rendimiento del Pool
            dataSource.setInitialSize(5);   //Número de conexiones que se crean al iniciar aplicación
            dataSource.setMaxTotal(20);     //Máximo 20 conexiones simultáneas
            dataSource.setMinIdle(2);       //Siempre mantiene 2 conexiones inactivas
            dataSource.setMaxIdle(10);      //No permite más de 10 conexiones inactivas
        }
        return dataSource;
    }

    //Solicita una conexión disponible al Pool.
    public static Connection getConnetion() throws SQLException {
        return getDataSource().getConnection();
    }

    // == MÉTODOS DE CIERRE para liberar recursos ==

    //Cierra el ResultSet que contiene los resultados de una consulta.
    public static void close(ResultSet rs){
        try {
            if (rs != null){
                rs.close();
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
    }

    //Cierra el Statement usado para ejecutar la sentencia SQL.
    public static void close(PreparedStatement stmt) {
        try {
            if (stmt != null) {
                stmt.close();
            }
        } catch (SQLException ex) {
            ex.printStackTrace(System.out);
        }
    }

    //devuelve la conexión física al pool para que otro servlet pueda usarla.
    public static void close(Connection conn){
        try {
            if (conn != null) {
                conn.close();
            }
        } catch (Exception ex) {
            ex.printStackTrace(System.out);
        }
    }
}
