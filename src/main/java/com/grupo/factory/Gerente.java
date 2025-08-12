package com.grupo.factory;

import java.util.Arrays;
import java.util.List;

public class Gerente implements Usuario {
    private final List<String> permisos = Arrays.asList("Inventario", "Reportes");

    @Override
    public String getRol() {
        return "Gerente";
    }

    @Override
    public boolean tienePermiso(String modulo) {
        return permisos.contains(modulo);
    }
}