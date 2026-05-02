package com.erp;

import com.erp.gestor.GestorDatos;
import com.erp.gestor.GestorDatosBD;
import com.erp.gestor.GestorDatosMemory;
import com.erp.gestor.IBD;
import com.erp.modelo.Cliente;

import java.util.List;
import java.util.Scanner;

public class App {

    private static GestorDatos gestor;
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        elegirGestor();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerInt("Elige una opción: ");
            switch (opcion) {
                case 1 -> insertar();
                case 2 -> buscar();
                case 3 -> actualizar();
                case 4 -> borrar();
                case 5 -> listarTodos();
                case 0 -> salir();
                default -> System.out.println("  Opción no válida.\n");
            }
        } while (opcion != 0);
    }

    private static void elegirGestor() {
    	System.out.println("----------------------------------------");
        System.out.println("    ERP - Gestión Clientes    ");
    	System.out.println("----------------------------------------");
        System.out.println("Selecciona el modo de almacenamiento:");
        System.out.println("  1. Memoria (volátil)");
        System.out.println("  2. Base de datos SQLite (persistente)");

        int modo = leerInt("Modo: ");
        if (modo == 2) {
            gestor = new GestorDatosBD();
        } else {
            gestor = new GestorDatosMemory();
            System.out.println("  Usando almacenamiento en memoria.");
        }
        System.out.println();
    }

    private static void mostrarMenu() {
    	System.out.println("----------------------------------------");
        System.out.println("  1. Insertar cliente    ");
        System.out.println("  2. Buscar cliente      ");
        System.out.println("  3. Actualizar cliente  ");
        System.out.println("  4. Borrar cliente      ");
        System.out.println("  5. Listar todos        ");
        System.out.println("  0. Salir               ");
    	System.out.println("----------------------------------------");
    }

    private static void insertar() {
        System.out.println("\n-- Insertar cliente --");
        int id          = leerInt("  ID: ");
        String nombre   = leerTexto("  Nombre: ");
        String direccion = leerTexto("  Dirección: ");
        gestor.insertar(new Cliente(id, nombre, direccion));
        System.out.println();
    }

    private static void buscar() {
        System.out.println("\n-- Buscar cliente --");
        int id = leerInt("  ID: ");
        Cliente c = gestor.buscar(id);
        if (c != null) {
            System.out.println("  Encontrado: " + c);
        } else {
            System.out.println("  Cliente no encontrado.");
        }
        System.out.println();
    }

    private static void actualizar() {
        System.out.println("\n-- Actualizar cliente --");
        int id = leerInt("  ID del cliente a modificar: ");
        if (gestor.buscar(id) == null) {
            System.out.println("  Cliente no encontrado.\n");
            return;
        }
        String nombre    = leerTexto("  Nuevo nombre: ");
        String direccion = leerTexto("  Nueva dirección: ");
        gestor.actualizar(new Cliente(id, nombre, direccion));
        System.out.println();
    }

    private static void borrar() {
        System.out.println("\n-- Borrar cliente --");
        int id = leerInt("  ID: ");
        gestor.borrar(id);
        System.out.println();
    }

    private static void listarTodos() {
        System.out.println("\n-- Listado de clientes --");
        List<Cliente> lista = gestor.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("  No hay clientes registrados.");
        } else {
            lista.forEach(c -> System.out.println("  " + c));
        }
        System.out.println();
    }

    private static void salir() {
        if (gestor instanceof IBD bd) {
            bd.cerrarConexion();
        }
        System.out.println("Adios...");
    }

    private static int leerInt(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Introduce un número válido.");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }
}
