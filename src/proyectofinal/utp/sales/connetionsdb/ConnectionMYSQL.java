/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectofinal.utp.sales.connetionsdb;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Asegúrate de que esta clase implemente la interfaz IConnection
public class ConnectionMYSQL implements IConnection { 

    // PASO CRÍTICO: Rellena estas variables con tus datos de MySQL
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver"; 
   // Archivo: ConnectionMYSQL.java
private static final String URL = "jdbc:mysql://localhost:3306/proyectofinal_db"; // DEBE SER 3306
    private static final String USER = "root"; // 
    private static final String PASS = ""; // 
    
    private Connection connection = null;

    // Constructor: Inicializa la conexión
    public ConnectionMYSQL() {
        try {
            // 1. Carga el Driver JDBC (Necesita el JAR del conector en tu proyecto)
            Class.forName(DRIVER);
            
            // 2. Abre la conexión
            this.connection = DriverManager.getConnection(URL, USER, PASS); 
            
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Error: El Driver JDBC de MySQL no fue encontrado.");
            System.err.println("Asegúrate de haber añadido el archivo JAR del conector a las librerías del proyecto.");
        } catch (SQLException e) {
            System.err.println("❌ Error de Conexión: Credenciales o Base de Datos incorrectas.");
            System.err.println("Asegúrate de que MySQL esté encendido y la BD '" + URL.split("/")[3] + "' exista.");
            System.err.println("Mensaje de error: " + e.getMessage());
        }
    }

    @Override
    public Boolean conectar() {
        // Devuelve true si la conexión se estableció en el constructor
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
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
    
    // Método para que el DAO obtenga la conexión abierta
    public Connection getConnection() {
        return this.connection;
    }
}
