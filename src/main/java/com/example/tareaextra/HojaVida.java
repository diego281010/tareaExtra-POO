package com.example.tareaextra;

public class HojaVida {
    private int id;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private String Genero;
    private String instruccion;

    public HojaVida() {}

    public HojaVida(int id, String nombre, String apellido, String telefono, String correo, String Genero, String instruccion) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.Genero = Genero;
        this.instruccion = instruccion;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public String getGenero() {
        return Genero;
    }

    public String getInstruccion() {
        return instruccion;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setGenero(String genero) {
        Genero = genero;
    }

    public void setInstruccion(String instruccion) {
        this.instruccion = instruccion;
    }
}
