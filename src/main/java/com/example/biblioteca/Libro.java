package com.example.biblioteca;

public class Libro {
    //Atributos privados
    private String ISBN;
    private String titulo;
    private boolean disponible;

    //constructor: cuando se crea un libro, se le dara isbn y titulo
    // y arranca en true porque lo estamos empezando a registrar
    public Libro(String ISBN, String titulo){
        this.ISBN = ISBN;
        this.titulo = titulo;
        this.disponible = true;
    }

    //getter para que la biblioteca lo busque
    public String getISBN(){
        return ISBN;
    }

    //getter para mostrarlo en pantalla
    public String getTitulo(){
        return titulo;
    }

    //si se puede prestar
    public boolean estaDisponible(){
        return disponible;
    }

    //pone disponible e igual a false
    public void marcarPrestado(){
        this.disponible = false;
    }

    //regresa valor, pone disponible e igual a true
    public void marcarDevuelto(){
        this.disponible = true;
    }
}
