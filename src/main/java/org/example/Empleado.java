package org.example;

class Empleado {
    private String nombre;
    private String departamento;
    private double salario;
    private int edad;

    public Empleado(String nombre, String departamento, double salario, int edad) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.salario = salario;
        this.edad = edad;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getDepartamento() {
        return this.departamento;
    }

    public double getSalario() {
        return this.salario;
    }

    public int getEdad() {
        return this.edad;
    }

    public String toString() {
        return this.nombre + " - " + this.departamento + " - $" + this.salario + " - " + this.edad + " años";
    }
}
