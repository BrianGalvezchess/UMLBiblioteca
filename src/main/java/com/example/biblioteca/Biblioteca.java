package com.example.biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Libro> libros;

    //constructor para inicializar la lista y agregar libros de ejemplo
    public Biblioteca() {
        libros = new ArrayList<>();
        libros.add(new Libro("12345", "Cien años de soledad"));
        libros.add(new Libro("202650", "El principito"));
        libros.add(new Libro("33454", "Don Quijote"));
    }

    //Metodo privado : buscar un libro por ISBN
    private Libro buscarLibro(String ISBN){
        for (Libro book : libros) {
            if (book.getISBN().equals(ISBN)) {
                return book; //encontro al libro
            }
        }
        return null; //no existe el libro
    }

    //consultar libro : mostrara todo el catalogo de los libros registrados desde un inicio
    public void consultarLibros(){
        System.out.println("------Catalogo-----");
        for (Libro book : libros) {
            String status = book.estaDisponible() ? "DISPONIBLE" : "PRESTADO";
            System.out.println("ISBN:" + book.getISBN() + " | " + book.getTitulo() + " | " + status);
        }
    }

    //consultar libro por isbn (mostrar un libro en especifico)
    public Libro consultarLibro(String ISBN){
        Libro book = buscarLibro(ISBN);
        if (book != null) {
            String status = book.estaDisponible() ? "DISPONIBLE" : "PRESTADO";
            System.out.println("Libro: " + book.getTitulo() + " | Estado del libro: " + status);
        }else {
            System.out.println("Libro no encontrado");
        }
        return book;
    }
    public void prestarLibro(String ISBN){
        Libro book = buscarLibro(ISBN);
        if (book == null) {
            System.out.println("Libro no encontrado");
            return;
        }
        if (!book.estaDisponible()) {
            System.out.println("Libro ya prestado");
            return;
        }
        book.marcarPrestado();
        System.out.println("Prestamo registrado: " + book.getTitulo());
    }

    public void devolverLibro(String ISBN, LocalDate fechaLimite){
        Libro book = buscarLibro(ISBN);
        if (book == null) {
            System.out.println("Libro no encontrado");
            return;
        }
        book.marcarDevuelto();
        System.out.println("devolucion registrada al sistema : " + book.getTitulo());

        //aqui entra la logica de multa (extends del caso de uso de aplicar la multa al estudiante)
        if (fechaLimite.isBefore(LocalDate.now())) {
            System.out.println("AVISO : la fecha limite fue " + fechaLimite + ". se aplicara una multa al estudiante");
        }
    }
}

