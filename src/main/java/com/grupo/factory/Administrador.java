package com.grupo.factory;

import java.util.Arrays;
import java.util.List;

public class Administrador implements Usuario {
    private final List<String> permisos = Arrays.asList("Inventario", "Reportes", "Configuracion");

    @Override
    public String getRol() {
        return "Administrador";
    }

    @Override
    public boolean tienePermiso(String modulo) {
        return permisos.contains(modulo);
    }
}