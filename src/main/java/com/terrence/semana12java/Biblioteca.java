/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.terrence.semana12java;
import java.util.*;
import java.util.stream.Collectors;
/**
 *
 * @author ASUS
 */
public class Biblioteca {
    final Map<String, Libro> catalogoPorIsbn;
    final Map<String, Usuario> usuariosPorId;
    private final Set<String> isbnsPrestados;

    public Biblioteca() {
        this.catalogoPorIsbn = new HashMap<>();
        this.usuariosPorId = new HashMap<>();
        this.isbnsPrestados = new HashSet<>();
    }
    public void anadirLibro(Libro libro) {
        if (libro == null || catalogoPorIsbn.containsKey(libro.getIsbn())) {
            System.out.println("Error: No se pudo añadir el libro. ISBN ya existe o es nulo.");
            return;
        }
        catalogoPorIsbn.put(libro.getIsbn(), libro);
        System.out.println("Libro añadido: " + libro.getTitulo());
    }

    public void quitarLibro(String isbn) {
        if (!catalogoPorIsbn.containsKey(isbn)) {
            System.out.println("Error: El libro con ISBN " + isbn + " no se encontró.");
            return;
        }
        if (isbnsPrestados.contains(isbn)) {
            System.out.println("Error: El libro está prestado y no se puede eliminar.");
            return;
        }
        Libro libroRemovido = catalogoPorIsbn.remove(isbn);
        System.out.println("Libro quitado: " + libroRemovido.getTitulo());
    }

    public void registrarUsuario(Usuario usuario) {
        if (usuario == null || usuariosPorId.containsKey(usuario.getId())) {
            System.out.println("Error: No se pudo registrar el usuario. ID ya existe o es nulo.");
            return;
        }
        usuariosPorId.put(usuario.getId(), usuario);
        System.out.println("Usuario registrado: " + usuario.getNombre());
    }

    public void darDeBajaUsuario(String id) {
        if (!usuariosPorId.containsKey(id)) {
            System.out.println("Error: El usuario con ID " + id + " no se encontró.");
            return;
        }
        Usuario usuario = usuariosPorId.get(id);
        if (!usuario.getIsbnsPrestados().isEmpty()) {
            System.out.println("Error: El usuario tiene libros prestados y no se puede dar de baja.");
            return;
        }
        usuariosPorId.remove(id);
        System.out.println("Usuario dado de baja: " + usuario.getNombre());
    }

    // Funcionalidades de Préstamo
    public void prestarLibro(String isbn, String idUsuario) {
        if (!catalogoPorIsbn.containsKey(isbn)) {
            System.out.println("Error: El libro no existe.");
            return;
        }
        if (!usuariosPorId.containsKey(idUsuario)) {
            System.out.println("Error: El usuario no existe.");
            return;
        }
        if (isbnsPrestados.contains(isbn)) {
            System.out.println("Error: El libro ya está prestado.");
            return;
        }

        Usuario usuario = usuariosPorId.get(idUsuario);
        usuario.prestarLibro(isbn);
        isbnsPrestados.add(isbn);
        System.out.println("Préstamo exitoso: " + catalogoPorIsbn.get(isbn).getTitulo() + " prestado a " + usuario.getNombre());
    }

    public void devolverLibro(String isbn, String idUsuario) {
        if (!isbnsPrestados.contains(isbn)) {
            System.out.println("Error: El libro no está prestado actualmente.");
            return;
        }
        if (!usuariosPorId.containsKey(idUsuario)) {
            System.out.println("Error: El usuario no existe.");
            return;
        }
        Usuario usuario = usuariosPorId.get(idUsuario);
        if (!usuario.getIsbnsPrestados().contains(isbn)) {
            System.out.println("Error: Este usuario no tiene este libro prestado.");
            return;
        }

        usuario.devolverLibro(isbn);
        isbnsPrestados.remove(isbn);
        System.out.println("Devolución exitosa: " + catalogoPorIsbn.get(isbn).getTitulo() + " devuelto por " + usuario.getNombre());
    }

    public List<Libro> buscarLibrosPorTitulo(String titulo) {
        return catalogoPorIsbn.values().stream()
                .filter(libro -> libro.getTitulo().equalsIgnoreCase(titulo))
                .collect(Collectors.toList());
    }

    public List<Libro> buscarLibrosPorAutor(String autor) {
        return catalogoPorIsbn.values().stream()
                .filter(libro -> libro.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
    }

    public List<Libro> buscarLibrosPorCategoria(String categoria) {
        return catalogoPorIsbn.values().stream()
                .filter(libro -> libro.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    public List<Libro> getLibrosPrestadosPorUsuario(String idUsuario) {
        Usuario usuario = usuariosPorId.get(idUsuario);
        if (usuario == null) {
            System.out.println("Error: Usuario no encontrado.");
            return Collections.emptyList();
        }
        return usuario.getIsbnsPrestados().stream()
                .map(isbn -> catalogoPorIsbn.get(isbn))
                .filter(Objects::nonNull) 
                .collect(Collectors.toList());
    }
}   

