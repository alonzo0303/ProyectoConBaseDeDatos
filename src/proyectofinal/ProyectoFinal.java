/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinal;

import proyectofinal.utp.sales.daos.ClienteDAO;
import proyectofinal.utp.sales.daos.MenuDAO;
import proyectofinal.utp.sales.entities.Cliente;
import proyectofinal.utp.sales.entities.Menu; 
import java.util.InputMismatchException;
import java.util.Scanner;

public class ProyectoFinal {
    
    // Suponiendo que tienes un ClienteDAO funcional. Si no existe, debes crearlo.
    // public static class ClienteDAO { public boolean insert(Cliente c) { return true; } } 

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("        SISTEMA DE GESTIÓN DE RESTAURANTE        ");
        System.out.println("=========================================");

        Cliente nuevoCliente = null; 
        ClienteDAO clienteDAO = new ClienteDAO(); 
        
        
        try {
            System.out.println("\n--- INSERCIÓN DE CLIENTE ---");
            System.out.print("Ingrese el ID del Cliente: ");
            int idCliente = scanner.nextInt();
            scanner.nextLine(); // Consumir nueva línea

            System.out.print("Ingrese el Nombre del Cliente: ");
            String nombreCliente = scanner.nextLine();
            
            System.out.print("Ingrese el Apellido del Cliente: ");
            String apellidoCliente = scanner.nextLine();
            
            System.out.print("Ingrese el DNI del Cliente: ");
            String dniCliente = scanner.nextLine();

            // Uso del Builder corregido
            nuevoCliente = new Cliente.Builder() 
                .id(idCliente)
                .nombre(nombreCliente)
                .apellido(apellidoCliente)
                .dni(dniCliente)
                .build();
            
            System.out.println("\nGUARDANDO DATOS DE CLIENTE...");
            
       if (clienteDAO.insert(nuevoCliente)) {
    System.out.println("CLIENTE GUARDADO EXITOSAMENTE.");
} else {
    System.out.println("ERROR: No se pudo guardar el cliente (Revisa la consola para detalles de duplicidad).");
}
// Cierre del try del cliente
} catch (InputMismatchException e) {
    System.out.println("ERROR: Entrada de datos de cliente inválida. Verifique el tipo de dato.");
    scanner.nextLine();
} catch (Exception e) {
    System.out.println(" Ocurrió un error inesperado al insertar cliente: " + e.getMessage());
}
        
        // --- INICIO DE LÓGICA DE INSERCIÓN DE PLATO DE MENÚ ---
        
        System.out.println("\n=========================================");
        System.out.println("        AGREGAR NUEVO PLATO AL MENÚ      ");
        System.out.println("=========================================");
        
        try {
            System.out.print("Ingrese el Nombre del Plato: ");
            String nombrePlato = scanner.nextLine();
            
            System.out.print("Ingrese la Descripción: ");
            String descripcionPlato = scanner.nextLine();

            System.out.print("Ingrese el Precio: ");
            double precioPlato = scanner.nextDouble(); 
            scanner.nextLine(); // Consumir nueva línea después de double
            
            // 1. Crear el Objeto Modelo Menu
            Menu nuevoPlato = new Menu(nombrePlato, descripcionPlato, precioPlato);
            
            // 2. Usar el DAO para guardar
            MenuDAO menuDAO = new MenuDAO();
            System.out.println("\nGUARDANDO DATOS DEL MENÚ...");

            if (menuDAO.insertar(nuevoPlato)) {
                System.out.println("PLATO GUARDADO EXITOSAMENTE.");
            } else {
                System.out.println("ERROR: No se pudo guardar el plato (Verifique la conexión y la tabla Menu).");
            }
        } catch (InputMismatchException e) {
             System.out.println("ERROR: Entrada de datos de menú inválida. Asegúrate de ingresar un número para el precio.");
             scanner.nextLine(); // Limpia el buffer
        } catch (Exception e) {
             System.out.println("Ocurrió un error inesperado al insertar menú: " + e.getMessage());
        }
    }
}