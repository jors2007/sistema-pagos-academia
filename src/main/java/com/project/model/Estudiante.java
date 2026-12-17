package com.project.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Estudiante extends Persona{
    private BigDecimal totalAbonado;
    private BigDecimal valorRestante;
    private LocalDate fechaRegistro;
    private Descuento descuento;
    private List<Inscripcion> inscripciones;
    private List<ClaseParticular> clasesParticulares;

    public Estudiante(){}

    public Estudiante(List<ClaseParticular> clasesParticulares, 
                    Descuento descuento, 
                    LocalDate fechaRegistro, 
                    List<Inscripcion> inscripciones, 
                    BigDecimal totalAbonado, 
                    BigDecimal valorRestante, 
                    String apellido, 
                    String correoElectronico, 
                    Integer id, String nombre, 
                    String telefono) {
        super(apellido, correoElectronico, id, nombre, telefono);
        this.clasesParticulares = clasesParticulares;
        this.descuento = descuento;
        this.fechaRegistro = fechaRegistro;
        this.inscripciones = inscripciones;
        this.totalAbonado = totalAbonado;
        this.valorRestante = valorRestante;
    }

    // Logica de negocio
    public void recalcularDeuda(){
        for (ClaseParticular claseParticular : clasesParticulares){

        }
        for (Inscripcion inscripcion: inscripcion){
            
        }
    }

    public void abonar(BigDecimal monto){
        if(monto.compareTo(BigDecimal.ZERO) > 0 && monto.compareTo(valorRestante) <= 0){
            valorRestante = valorRestante.subtract(monto);
            totalAbonado = totalAbonado.add(monto);
        }
    }

    // Getters and Setters
    public BigDecimal getTotalAbonado() {
        return totalAbonado;
    }

    public BigDecimal getValorRestante() {
        return valorRestante;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public Descuento getDescuento() {
        return descuento;
    }

    public List<Inscripcion> getInscripciones() {
        return inscripciones;
    }

    public List<ClaseParticular> getClasesParticulares() {
        return clasesParticulares;
    }

    public void setTotalAbonado(BigDecimal totalAbonado) {
        this.totalAbonado = totalAbonado;
    }

    public void setValorRestante(BigDecimal valorRestante) {
        this.valorRestante = valorRestante;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public void setDescuento(Descuento descuento) {
        this.descuento = descuento;
    }

    public void setInscripciones(List<Inscripcion> inscripciones) {
        this.inscripciones = inscripciones;
    }

    public void setClasesParticulares(List<ClaseParticular> clasesParticulares) {
        this.clasesParticulares = clasesParticulares;
    }

}
