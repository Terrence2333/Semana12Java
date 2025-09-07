/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.terrence.semana12java;
import java.util.List;
/**
 *
 * @author ASUS
 */
public class Semana12Java {

    public static void main(String[] args) {
 
        Biblioteca biblioteca = new Biblioteca();

        // 1. Registrar usuarios
        biblioteca.registrarUsuario(new Usuario("U1", "Ana"));
        biblioteca.registrarUsuario(new Usuario("U2", "Luis"));

        // 2. Añadir libros
        biblioteca.anadirLibro(new Libro("ISBN-001", "Clean Code", "Robert C. Martin", "Software"));
        biblioteca.anadirLibro(new Libro("ISBN-002", "Effective Java", "Joshua Bloch", "Java"));

        // 3. Prestar libros
        biblioteca.prestarLibro("U1", "ISBN-001");
        biblioteca.prestarLibro("U2", "ISBN-002");

        // 4. Listar y imprimir libros prestados por "U1"
        List<Libro> librosPrestadosAna = biblioteca.getLibrosPrestadosPorUsuario("U1");
        librosPrestadosAna.forEach(System.out::println);

        // 5. Devolver libro
        biblioteca.devolverLibro("U1", "ISBN-001");

        // 6. Buscar e imprimir libros por autor "Bloch"
        List<Libro> librosPorBloch = biblioteca.buscarLibrosPorAutor("Bloch");
        librosPorBloch.forEach(System.out::println);

        // 7. Buscar e imprimir libros por categoría "Software"
        List<Libro> librosPorSoftware = biblioteca.buscarLibrosPorCategoria("Software");
        librosPorSoftware.forEach(System.out::println);
    }
}

