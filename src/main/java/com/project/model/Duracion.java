package com.project.model;

import java.time.LocalDate;
import java.time.Period;

import jakarta.persistence.Embeddable;

@Embeddable
public class Duracion {
    private LocalDate inicio;
    private LocalDate fin;
    

    public Duracion(){}

    public Duracion(LocalDate fin, LocalDate inicio) {
        this.fin = fin;
        this.inicio = inicio;
    }

    // Logica de negocio
    public Period calcularDuracion() {
        return Period.between(inicio, fin);
    }

    public LocalDate getInicio() {
        return inicio;
    }

    public LocalDate getFin() {
        return fin;
    }

    public void setInicio(LocalDate inicio) {
        this.inicio = inicio;
    }

    public void setFin(LocalDate fin) {
        this.fin = fin;
    }


}
