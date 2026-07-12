package com.example.parcial1edwins.models;

public class Item {

    private int id;

    private String nombre;

    private String apellido;

    private String cip;

    private String cargo;

    private String edificio;

    private String dia;

    private String hora;

    private String descripcion;

    private String foto1;

    private String foto2;

    private String foto3;

    private String foto4;

    public Item(
            int id,
            String nombre,
            String apellido,
            String cip,
            String cargo,
            String edificio,
            String dia,
            String hora,
            String descripcion,
            String foto1,
            String foto2,
            String foto3,
            String foto4
    ) {

        this.id = id;

        this.nombre = nombre;

        this.apellido = apellido;

        this.cip = cip;

        this.cargo = cargo;

        this.edificio = edificio;

        this.dia = dia;

        this.hora = hora;

        this.descripcion = descripcion;

        this.foto1 = foto1;

        this.foto2 = foto2;

        this.foto3 = foto3;

        this.foto4 = foto4;
    }

    // GETTERS

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCip() {
        return cip;
    }

    public String getCargo() {
        return cargo;
    }

    public String getEdificio() {
        return edificio;
    }

    public String getDia() {
        return dia;
    }

    public String getHora() {
        return hora;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFoto1() {
        return foto1;
    }

    public String getFoto2() {
        return foto2;
    }

    public String getFoto3() {
        return foto3;
    }

    public String getFoto4() {
        return foto4;
    }

    // SETTERS

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setCip(String cip) {
        this.cip = cip;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setEdificio(String edificio) {
        this.edificio = edificio;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFoto1(String foto1) {
        this.foto1 = foto1;
    }

    public void setFoto2(String foto2) {
        this.foto2 = foto2;
    }

    public void setFoto3(String foto3) {
        this.foto3 = foto3;
    }

    public void setFoto4(String foto4) {
        this.foto4 = foto4;
    }
}