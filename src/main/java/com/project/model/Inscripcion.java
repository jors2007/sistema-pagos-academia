package com.project.model;

import java.time.LocalDate;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "inscripciones")
public class Inscripcion {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Integer numeroInscripcion;

    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name="estudiante_id", nullable=false)
    public Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name="curso_id", nullable=false)
    public Curso curso;

    public Inscripcion() {}

    public Inscripcion(Curso curso, Estudiante estudiante, LocalDate fecha, Integer numeroInscripcion) {
        this.curso = curso;
        this.estudiante = estudiante;
        this.fecha = fecha;
        this.numeroInscripcion = numeroInscripcion;
    }

    public Integer getNumeroInscripcion() {
        return numeroInscripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setNumeroInscripcion(Integer numeroInscripcion) {
        this.numeroInscripcion = numeroInscripcion;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
}
