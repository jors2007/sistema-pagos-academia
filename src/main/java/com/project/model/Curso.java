package com.project.model;
import java.math.BigDecimal;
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
@Table(name = "curso")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int numeroDeCurso;
    private String nombre;

    @Enumerated(EnumType.STRING)
    private Materia materia;

    @Column(precision=10,scale=2)
    private BigDecimal valor;

    @Embedded
    private Duracion duracion;

    @ManyToOne
    @JoinColumn(name= "profesor_id", nullable=false)
    private Profesor profesor;

    @OneToMany(mappedBy="curso")
    private List<Inscripcion> inscripciones;

    public Curso() {}

    public Curso(Duracion duracion, List<Inscripcion> inscripciones, Materia materia, String nombre, int numeroDeCurso, Profesor profesor, BigDecimal valor) {
        this.duracion = duracion;
        this.inscripciones = inscripciones;
        this.materia = materia;
        this.nombre = nombre;
        this.numeroDeCurso = numeroDeCurso;
        this.profesor = profesor;
        this.valor = valor;
    }

    public int getNumeroDeCurso() {
        return numeroDeCurso;
    }

    public String getNombre() {
        return nombre;
    }

    public Materia getMateria() {
        return materia;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public Duracion getDuracion() {
        return duracion;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public List<Inscripcion> getInscripciones() {
        return inscripciones;
    }

    public void setNumeroDeCurso(int numeroDeCurso) {
        this.numeroDeCurso = numeroDeCurso;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public void setDuracion(Duracion duracion) {
        this.duracion = duracion;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public void setInscripciones(List<Inscripcion> inscripciones) {
        this.inscripciones = inscripciones;
    }

}
