package com.grupo;

import com.grupo.factory.Usuario;
import com.grupo.factory.UsuarioFactory;
import com.grupo.proxy.*;

public class Main {
    public static void main(String[] args) {

        // Crear usuarios con Factory
        Usuario empleado = UsuarioFactory.crearUsuario("Empleado");
        Usuario gerente = UsuarioFactory.crearUsuario("Gerente");
        Usuario admin = UsuarioFactory.crearUsuario("Administrador");

        // Crear módulos
        Modulo reportes = new ModuloReportes();
        Modulo inventario = new ModuloInventario();

        // Probar accesos usando Proxy
        System.out.println("\n--- Acceso como Empleado ---");
        new ModuloProxy(reportes, empleado, "Reportes").mostrar();
        new ModuloProxy(inventario, empleado, "Inventario").mostrar();

        System.out.println("\n--- Acceso como Gerente ---");
        new ModuloProxy(reportes, gerente, "Reportes").mostrar();
        new ModuloProxy(inventario, gerente, "Inventario").mostrar();

        System.out.println("\n--- Acceso como Administrador ---");
        new ModuloProxy(reportes, admin, "Reportes").mostrar();
        new ModuloProxy(inventario, admin, "Inventario").mostrar();
    }
}
