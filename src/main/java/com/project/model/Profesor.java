package com.project.model;

import java.math.BigDecimal;

public class Profesor extends Persona {
    private BigDecimal margenGanancia;

    public Profesor(){}

    public Profesor(BigDecimal margenGanancia, String apellido, String correoElectronico, Integer id, String nombre, String telefono) {
        super(apellido, correoElectronico, id, nombre, telefono);
        this.margenGanancia = margenGanancia;
    }


    public BigDecimal getMargenGanancia() {
        return margenGanancia;
    }

    public void setMargenGanancia(BigDecimal margenGanancia) {
        this.margenGanancia = margenGanancia;
    }
}
