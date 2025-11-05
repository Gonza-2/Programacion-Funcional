package org.example;

import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        List<Alumno> alumnos = List.of(
                new Alumno("Ana", 8.5, "A"),
                new Alumno("Bruno", 6.0, "B"),
                new Alumno("Carla", 9.0, "A"),
                new Alumno("Diego", 7.0, "C"),
                new Alumno("Elena", 5.5, "B"),
                new Alumno("Facundo", 8.0, "C"),
                new Alumno("Gonzalo", 10.0, "A")
        );

        System.out.println("--- ALUMNOS ---");
        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase(Locale.ROOT))
                .sorted()
                .toList();
        System.out.println("Aprobados: " + aprobados);

        double promedioNotas = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0);
        System.out.println("Promedio general de notas: " + promedioNotas);

        Map<String, List<Alumno>> agrupadosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println("Alumnos por curso: " + agrupadosPorCurso);

        // Top 3 mejores promedios
        List<Alumno> top3 = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .toList();
        System.out.println("Top 3 mejores promedios: " + top3);

        List<Producto> productos = List.of(
                new Producto("Auriculares", "Electronica", 150.0, 10),
                new Producto("Mouse", "Electronica", 80.0, 25),
                new Producto("Teclado", "Electronica", 120.0, 5),
                new Producto("Libro Java", "Libros", 250.0, 4),
                new Producto("Cuaderno", "Papeleria", 50.0, 100),
                new Producto("Smartphone", "Electronica", 350.0, 3)
        );

        System.out.println("\n--- PRODUCTOS ---");
        List<Producto> caros = productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .toList();
        System.out.println("Productos con precio > 100: " + caros);

        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(Producto::getCategoria, Collectors.summingInt(Producto::getStock)));
        System.out.println("Stock total por categoria: " + stockPorCategoria);

        double promedioPrecio = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0);
        System.out.println("Promedio de precios: " + promedioPrecio);

        List<Libro> libros = List.of(
                new Libro("Algoritmos", "Cormen", 1312, 120.0),
                new Libro("Pequenas cosas", "Martinez", 280, 45.0),
                new Libro("Programacion en Java", "Perez", 350, 90.0),
                new Libro("Estructuras de Datos", "Perez", 420, 150.0),
                new Libro("Ficciones", "Borges", 200, 60.0)
        );

        System.out.println("\n--- LIBROS ---");
        List<String> titulosMas300 = libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .toList();
        System.out.println("Titulos con mas de 300 paginas: " + titulosMas300);

        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0);
        System.out.println("Promedio de paginas: " + promedioPaginas);

        Optional<Libro> masCaro = libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio));
        System.out.println("Libro mas caro: " + masCaro.orElse(null));

        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(Libro::getAutor, Collectors.counting()));
        System.out.println("Cantidad de libros por autor: " + librosPorAutor);

        List<Empleado> empleados = List.of(
                new Empleado("Hugo", "Ventas", 2200.0, 30),
                new Empleado("Irene", "RRHH", 1800.0, 25),
                new Empleado("Jorge", "IT", 3200.0, 28),
                new Empleado("Laura", "IT", 2100.0, 22),
                new Empleado("Marcos", "Ventas", 2500.0, 35)
        );

        System.out.println("\n--- EMPLEADOS ---");
        List<Empleado> salarioMayor2000 = empleados.stream()
                .filter(e -> e.getSalario() > 2000)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .toList();
        System.out.println("Empleados con salario > 2000: " + salarioMayor2000);

        double promedioSalario = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0);
        System.out.println("Promedio salarial general: " + promedioSalario);

        Map<String, Double> salariosPorDepto = empleados.stream()
                .collect(Collectors.groupingBy(Empleado::getDepartamento, Collectors.summingDouble(Empleado::getSalario)));
        System.out.println("Suma de salarios por departamento: " + salariosPorDepto);

        List<String> dosMasJovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .toList();
        System.out.println("Dos empleados mas jovenes: " + dosMasJovenes);
    }
}
