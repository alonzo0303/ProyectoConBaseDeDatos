/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package proyectofinal.utp.sales.connetionsdb;

import java.sql.Connection; // <-- Asegúrate de tener este import

public interface IConnection {

    Boolean conectar();

    void desconectar();
    
    // ⚠️ ¡DEBES AGREGAR ESTA LÍNEA!
    Connection getConnection(); 
}