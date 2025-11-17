/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectofinal.utp.sales.daos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet; 
import java.util.List;
import proyectofinal.utp.sales.connetionsdb.ConnectionFactory;
import proyectofinal.utp.sales.connetionsdb.ConnectionFactory.DBType;
import proyectofinal.utp.sales.entities.Cliente;
import proyectofinal.utp.sales.repositories.ICustomerRepository;
// ... (Otros imports necesarios si los tenías)

public class ClienteDAO implements ICustomerRepository {
    
    //  está implementado en la Interfaz IConnection
    private Connection getConnection() throws SQLException {
        // Adaptamos la lógica de conexión que usaste en tu código
        return ConnectionFactory.getConnection(DBType.MYSQL).getConnection();
    }

    @Override
    public boolean insert(Cliente cliente) { 
        Connection conn = null;
        PreparedStatement ps = null;
        String sql = "INSERT INTO Cliente (id, nombre, apellido, dni) VALUES (?, ?, ?, ?)";
        
        try {
            conn = getConnection();
            ps = conn.prepareStatement(sql);

            // Asignar los valores del objeto Cliente
            ps.setInt(1, cliente.getIdCliente());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellido());
            ps.setString(4, cliente.getDni());

            int filasAfectadas = ps.executeUpdate();
            
            if (filasAfectadas > 0) {
                System.out.println("Inserción de cliente " + cliente.getNombre() + " exitosa.");
                return true; 
            } else {
                return false;
            }

        } catch (SQLException e) {
            System.err.println("Error al insertar cliente en la BD: " + e.getMessage());
            e.printStackTrace();
            return false; 
        } finally {
           
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar recursos: " + ex.getMessage());
            }
        }
    }
    
    // --- MÉTODOS DE LA INTERFAZ  

    @Override
    public Cliente listByDNI(String dni) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Cliente update(Cliente t) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void delete(Integer id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Cliente listById(Integer id) {
        // Implementación del listById que ya tenías (solo cambiamos la clase Cliente.builder() por new Cliente.Builder())
        Connection cn = null;    
        PreparedStatement ps = null;    
        ResultSet rs = null; 
        Cliente cliente = null;

        String sql = "SELECT id, nombre, apellido, dni FROM Cliente WHERE id = ?";    

        try {
            cn = getConnection();
            ps = cn.prepareStatement(sql);
            ps.setInt(1, id); 
            rs = ps.executeQuery();
            
            if (rs.next()) {
                cliente = new Cliente.Builder() // <--- Usamos new Cliente.Builder()
                                     .id(rs.getInt("id"))
                                     .nombre(rs.getString("nombre"))
                                     .apellido(rs.getString("apellido"))
                                     .dni(rs.getString("dni"))
                                     .build();
            }
        } catch (Exception e) {
            System.err.println("Error al buscar cliente por ID: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (cn != null) cn.close();
            } catch (SQLException ex) {
                // Manejo de error de cierre
            }
        }
        return cliente;
    }

    @Override
    public List<Cliente> list() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}