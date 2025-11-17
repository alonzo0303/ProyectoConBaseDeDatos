/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package proyectofinal.utp.sales.repositories;

import java.util.List;

/**
 *
 * @author Administrador
 */
public interface ICRUD <T>{
   // El método insert debe retornar boolean para indicar éxito/fracaso
    boolean insert(T t); 
    
    // El resto de los métodos
    T listByDNI(String dni); 
    T listById(Integer id);
    T update(T t);
    void delete(Integer id);
    List<T> list();
}