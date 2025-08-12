package com.grupo.factory;

public class UsuarioFactory {
    public static Usuario crearUsuario(String rol) {
        switch (rol.toLowerCase()) {
            case "empleado":
                return new Empleado();
            case "gerente":
                return new Gerente();
            case "administrador":
                return new Administrador();
            default:
                throw new IllegalArgumentException("Rol desconocido: " + rol);
        }
    }
}