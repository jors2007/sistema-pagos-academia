package com.project.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="clases_particular")
public class ClaseParticular {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private int numeroDeClase;

    @Enumerated(EnumType.STRING)
    private Materia materia;

    private int horaDeClases;

    @Column(precision = 10, scale = 2)
    private BigDecimal valorPorHora;

    @Column(precision = 10, scale = 2)
    private BigDecimal valorTotal;

    @ManyToOne
    @JoinColumn(name = "profesor_id", nullable = false)
    private List<Estudiante> estudiantes;
    
    @OneToMany(mappedBy="ClasesParticulares")
    private Profesor profesor;
    
    public ClaseParticular(){this.estudiantes = new ArrayList<>();}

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
