package com.Ubam.Medicamento.model;

public class Medicamento {
    private String clave;
    private String nombre;
    private double precio;
    private int existencias;
    public Medicamento() {}
    public Medicamento(String clave, String nombre, double precio, int existencias) {
        this.clave = clave;
        this.nombre = nombre;
        this.precio = precio;
        this.existencias = existencias;
    }
    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getExistencias() { return existencias; }
    public void setExistencias(int existencias) { this.existencias = existencias; }
}


