package com.project.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name= "estudiante")
public class Estudiante extends Persona{

    @Column(precision = 10, scale = 2)
    private BigDecimal totalAbonado;

    @Column(precision = 10, scale = 2)
    private BigDecimal valorRestante;

    private LocalDate fechaRegistro;

    private Descuento descuento;

    @OneToMany(mappedBy="estudiante")
    private List<Inscripcion> inscripciones;

    @ManyToMany
    @JoinTable(
        name = "estudiante_clase_particular",
        joinColumns = @JoinColumn(name = "estudiante_id"),
        inverseJoinColumns = @JoinColumn(name = "clase_particular_id")
    )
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
    public void recalcularDeuda() {
        BigDecimal subtotalCursos = BigDecimal.ZERO;
        BigDecimal subtotalClases = BigDecimal.ZERO;

        for (Inscripcion inscripcion : inscripciones) {
            if (inscripcion.getCurso() != null && inscripcion.getCurso().getValor() != null) {
                subtotalCursos = subtotalCursos.add(inscripcion.getCurso().getValor());
            }
        }

        // Validación si se aplica descuento
        if (this.descuento != null && this.inscripciones.size() >= this.descuento.getMinCurso()) {
            BigDecimal montoDescuento = subtotalCursos.multiply(this.descuento.getPorcentaje());
            subtotalCursos = subtotalCursos.subtract(montoDescuento);
        } else {
            this.descuento = null;
        }

        for (ClaseParticular claseParticular : clasesParticulares) {
            claseParticular.calcularValorTotal();
            if (claseParticular.getValorTotal() != null) {
                subtotalClases = subtotalClases.add(claseParticular.getValorTotal());
            }
        }

        BigDecimal totalGeneral = subtotalCursos.add(subtotalClases);
        BigDecimal abonado = (this.totalAbonado != null) ? this.totalAbonado : BigDecimal.ZERO;

        this.valorRestante = totalGeneral.subtract(abonado);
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
