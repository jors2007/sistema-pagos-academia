package com.project.model;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "descuento")
public class Descuento {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Integer numeroDescuento;

    @Column(precision=10,scale=2)
    private BigDecimal porcentaje;

    private int minCurso;
    private List<Estudiante> estudiantes;

    public Descuento(){}

    public Descuento(List<Estudiante> estudiantes, int minCurso, Integer numeroDescuento, BigDecimal porcentaje) {
        this.estudiantes = estudiantes;
        this.minCurso = minCurso;
        this.numeroDescuento = numeroDescuento;
        this.porcentaje = porcentaje;
    }

    public Integer getNumeroDescuento() {
        return numeroDescuento;
    }

    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    public int getMinCurso() {
        return minCurso;
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setNumeroDescuento(Integer numeroDescuento) {
        this.numeroDescuento = numeroDescuento;
    }

    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
    }

    public void setMinCurso(int minCurso) {
        this.minCurso = minCurso;
    }

    public void setEstudiantes(List<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }
}
