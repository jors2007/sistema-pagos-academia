package com.project.model;

import java.math.BigDecimal;
import java.util.List;

public class ClaseParticular {
    private int numeroDeClase;
    private Materia materia;
    private int horaDeClases;
    private BigDecimal valorPorHora;
    private BigDecimal valorTotal;
    private List<Estudiante> estudiantes;
    private Profesor profesor;
    
    public ClaseParticular(){}

    public ClaseParticular(List<Estudiante> estudiantes, 
                            int horaDeClases, 
                            Materia materia, 
                            int numeroDeClase, 
                            Profesor profesor, 
                            BigDecimal valorPorHora) {
        this.estudiantes = estudiantes;
        this.horaDeClases = horaDeClases;
        this.materia = materia;
        this.numeroDeClase = numeroDeClase;
        this.profesor = profesor;
        this.valorPorHora = valorPorHora;
    }

    // Logica de negocio
    public void calcularValorTotal(){
        BigDecimal horaDeClases = BigDecimal.valueOf(this.horaDeClases);
        valorTotal = horaDeClases.multiply(valorPorHora);
    }

    // Getters and Setters
    public int getNumeroDeClase() {
        return numeroDeClase;
    }

    public Materia getMateria() {
        return materia;
    }

    public int getHoraDeClases() {
        return horaDeClases;
    }

    public BigDecimal getValorPorHora() {
        return valorPorHora;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setNumeroDeClase(int numeroDeClase) {
        this.numeroDeClase = numeroDeClase;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public void setHoraDeClases(int horaDeClases) {
        this.horaDeClases = horaDeClases;
    }

    public void setValorPorHora(BigDecimal valorPorHora) {
        this.valorPorHora = valorPorHora;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public void setEstudiantes(List<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }
}
