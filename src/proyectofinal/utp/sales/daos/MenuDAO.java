/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectofinal.utp.sales.daos;
import proyectofinal.utp.sales.entities.Menu;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import proyectofinal.utp.sales.connetionsdb.ConnectionFactory;
import proyectofinal.utp.sales.connetionsdb.ConnectionFactory.DBType;

public class MenuDAO {
    
    // Método privado para obtener la conexión a la BD
    private Connection getConnection() throws SQLException {
        // Adaptamos esta línea para usar la fábrica de conexiones de tu proyecto
        // Si tu código usa un tipo específico (ej. MySQL), se devuelve esa conexión.
        return ConnectionFactory.getConnection(DBType.MYSQL).getConnection();
    }

    public boolean insertar(Menu plato) {
        PreparedStatement stmt = null;
        Connection conn = null;

        String sql = "INSERT INTO Menu (nombre, descripcion, precio) VALUES (?, ?, ?)";

        try {
            conn = getConnection(); // Intenta obtener la conexión
            if (conn == null) {
                System.err.println("Error de conexión: La conexión es nula.");
                return false;
            }
            
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, plato.getNombre());
            stmt.setString(2, plato.getDescripcion());
            stmt.setDouble(3, plato.getPrecio());

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar plato en la BD: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar recursos del menú: " + ex.getMessage());
            }
        }
    }
}