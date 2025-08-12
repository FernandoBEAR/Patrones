package com.grupo.proxy;
import com.grupo.factory.Usuario;

public class ModuloProxy implements Modulo {
    private final Modulo moduloReal;
    private final Usuario usuario;
    private final String nombreModulo;

    public ModuloProxy(Modulo moduloReal, Usuario usuario, String nombreModulo) {
        this.moduloReal = moduloReal;
        this.usuario = usuario;
        this.nombreModulo = nombreModulo;
    }

    @Override
    public void mostrar() {
        if (usuario.tienePermiso(nombreModulo)) {
            System.out.println("✅ Acceso permitido para " + usuario.getRol() + " al módulo: " + nombreModulo);
            moduloReal.mostrar();
        } else {
            System.out.println("⛔ Acceso denegado para " + usuario.getRol() + " al módulo: " + nombreModulo);
        }
    }
}