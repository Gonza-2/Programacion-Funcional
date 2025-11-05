package org.example;

class Libro {
    private String titulo;
    private String autor;
    private int paginas;
    private double precio;

    public Libro(String titulo, String autor, int paginas, double precio) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.precio = precio;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public String getAutor() {
        return this.autor;
    }

    public int getPaginas() {
        return this.paginas;
    }

    public double getPrecio() {
        return this.precio;
    }

    public String toString() {
        return this.titulo + " - " + this.autor + " - " + this.paginas + " págs - $" + this.precio;
    }
}
