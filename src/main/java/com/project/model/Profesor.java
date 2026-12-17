package com.project.model;
import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesor")
public class Profesor extends Persona {
    @Column(precision=10,scale=2)
    private BigDecimal margenGanancia;

    @OneToMany(mappedBy = "profesor")
    private List<ClaseParticular> clasesParticulares;

    @OneToMany(mappedBy = "profesor")
    private List<Curso> cursos;

    public Profesor(){}

    public Profesor(List<ClaseParticular> clasesParticulares, List<Curso> cursos, String apellido, String correoElectronico, Integer id, String nombre, String telefono) {
        super(apellido, correoElectronico, id, nombre, telefono);
        this.clasesParticulares = clasesParticulares;
        this.cursos = cursos;
    }

    // Logica de negocio
    public void calcularMargeDeGanancia(){
        for (ClaseParticular claseParticular: clasesParticulares){
            claseParticular.calcularValorTotal();
            BigDecimal valorClaseParticular = claseParticular.getValorTotal();
            margenGanancia = margenGanancia.add(valorClaseParticular);
        }
        for (Curso curso: cursos){
            BigDecimal valorCurso = curso.getValor();
            margenGanancia = margenGanancia.add(valorCurso);
        }
    }

    // Getters and Setters
    public BigDecimal getMargenGanancia() {
        return margenGanancia;
    }

    public List<ClaseParticular> getClasesParticulares() {
        return clasesParticulares;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void setMargenGanancia(BigDecimal margenGanancia) {
        this.margenGanancia = margenGanancia;
    }

    public void setClasesParticulares(List<ClaseParticular> clasesParticulares) {
        this.clasesParticulares = clasesParticulares;
    }

    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }

}
