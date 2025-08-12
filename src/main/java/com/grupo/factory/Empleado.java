package com.grupo.factory;

import java.util.Arrays;
import java.util.List;

public class Empleado implements Usuario {
    private final List<String> permisos = Arrays.asList("Inventario");

    @Override
    public String getRol() {
        return "Empleado";
    }

    @Override
    public boolean tienePermiso(String modulo) {
        return permisos.contains(modulo);
    }
}