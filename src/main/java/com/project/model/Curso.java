package com.project.model;
import java.math.BigDecimal;
import java.util.List;

public class Curso {
    private int numeroDeCurso;
    private String nombre;
    private Materia materia;
    private BigDecimal valor;
    private Duracion duracion;
    private Profesor profesor;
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
