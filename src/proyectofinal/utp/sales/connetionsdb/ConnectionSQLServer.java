/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectofinal.utp.sales.connetionsdb;
import java.sql.Connection; 
import java.sql.DriverManager; 
import java.sql.SQLException; 

public class ConnectionSQLServer implements IConnection {

    private static final String DRIVER = "com.microsoft.sqlserver.jdbc.SQLServerDriver"; // Driver de SQL Server
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=proyectofinal_db"; 
    private static final String USER = "sa"; // Usuario de SQL Server
    private static final String PASS = "tu_contraseña_sql"; // Contraseña de SQL Server
    
    private Connection connection = null; 

    public ConnectionSQLServer() {
        try {
            Class.forName(DRIVER);
            this.connection = DriverManager.getConnection(URL, USER, PASS); 
        } catch (Exception e) {
            System.err.println(" Error al inicializar la conexión SQL Server: " + e.getMessage());
        }
    }

    @Override
    public Boolean conectar() {
        return this.connection != null;
    }

    @Override
    public void desconectar() {
        try {
            if (this.connection != null && !this.connection.isClosed()) {
                this.connection.close();
                this.connection = null;
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión SQL Server: " + e.getMessage());
        }
    }
    
    // Método para el DAO
    public Connection getConnection() {
        return this.connection;
    }
}