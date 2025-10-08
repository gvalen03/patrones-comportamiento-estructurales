package edu.unicauca.patrones.state;

public interface Estado {
    void avanzar(ProyectoDeGrado proyecto);
    void corregir(ProyectoDeGrado proyecto);
}