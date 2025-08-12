package com.grupo.factory;

public interface Usuario {
    String getRol();
    boolean tienePermiso(String modulo);
}