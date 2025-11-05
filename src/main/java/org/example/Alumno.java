package org.example;

class Alumno {
    private String nombre;
    private double nota;
    private String curso;

    public Alumno(String nombre, double nota, String curso) {
        this.nombre = nombre;
        this.nota = nota;
        this.curso = curso;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getNota() {
        return this.nota;
    }

    public String getCurso() {
        return this.curso;
    }

    public String toString() {
        return this.nombre + " - Nota: " + this.nota + " - Curso: " + this.curso;
    }
}
