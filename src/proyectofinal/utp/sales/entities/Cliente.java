/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectofinal.utp.sales.entities;

/**
 *
 * @author Administrador
 */
public class Cliente {
 // Campos (Propiedades)
    private Integer id;
    private String nombre;
    private String apellido;
    private String dni;
    
   
    public Cliente(int idCliente, String nombreCliente, String apellidoCliente, String dniCliente) {}
    
    // GETTERS 
    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getDni() { return dni; }

    public int getIdCliente() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // Método estático de acceso al Builder 
    public static class Builder {
    // 1. Atributos del Builder que corresponden a los datos de Cliente
    private int idCliente;
    private String nombreCliente;
    private String apellidoCliente;
    private String dniCliente;

    public Builder() {
        // Constructor vacío
    }
    public Builder apellido(String apellido) {
   
    this.apellidoCliente = apellido; 
    return this;
}

public Builder dni(String dni) {
   
    this.dniCliente = dni; 
    return this;
}
    // 2. Métodos del Builder para asignar los valores
    public Builder id(int id) {
        this.idCliente = id;
        return this; // Permite el encadenamiento (builder.id().nombre()...)
    }

    public Builder nombre(String nombre) {
        this.nombreCliente = nombre;
        return this;
    }
    // ... métodos para apellido y dni ...

    // 3. Método final para construir el objeto Cliente
    public Cliente build() {
        return new Cliente(idCliente, nombreCliente, apellidoCliente, dniCliente);
    }
}
}
