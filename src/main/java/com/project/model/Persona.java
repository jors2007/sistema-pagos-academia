package com.project.model;

public class Persona {
    private Integer id;
    private String nombre;
    private String apellido;
    private String correoElectronico;
    private String telefono;

    public Persona() {
    }

    public Persona(String apellido, String correoElectronico, Integer id, String nombre, String telefono) {
        this.apellido = apellido;
        this.correoElectronico = correoElectronico;
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
    }


    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
