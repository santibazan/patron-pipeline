package com.example.pipeline_ejemplo.Models;

public class Empleado {
    private String nombre;
    private String sector;
    private double salario;

    public Empleado(String nombre, String sector, double salario) {
        this.nombre = nombre;
        this.sector = sector;
        this.salario = salario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSector() {
        return sector;
    }

    public double getSalario() {
        return salario;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString(){
        return nombre + " - $" + salario + " - " + sector;
    }
}
