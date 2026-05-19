package com.example.biblioteca;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        int opcion;

        //menu repetitivo con while- no terminara hasta que se eliga salir
        do {
            System.out.println("---SISTEMA DE BIBLIOTECA---");
            System.out.println("1.Consultar todos los libros");
            System.out.println("2.Consultar libro por ISBN");
            System.out.println("3.Prestar libro");
            System.out.println("4.Devolver libro");
            System.out.println("5.Salir");
            System.out.println("Elige una opcion del menu: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    biblioteca.consultarLibros();
                    break;
                case 2:
                    System.out.println("ISBN por libro: ");
                    String ISBN2 = sc.nextLine();
                    biblioteca.consultarLibro(ISBN2);
                    break;
                case 3:
                    System.out.println("ISBN del libro a prestar: ");
                    String ISBN3 = sc.nextLine();
                    biblioteca.prestarLibro(ISBN3);
                    break;
                case 4:
                    System.out.println("ISBN del libro a devolver : ");
                    String ISBN4 = sc.nextLine();
                    System.out.println("Fecha limite (yyyy-MM-dd): ");
                    String fechaStr = sc.nextLine();
                    LocalDate fechaLimite = LocalDate.parse(fechaStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                    biblioteca.devolverLibro(ISBN4, fechaLimite);
                    break;
                case 5:
                    System.out.println("¡HASTA LUEGO, GRACIAS POR USAR LA BIBLIOTECA, BUEN DIA!");
                    break;

                default:
                    System.out.println("OPCION NO VÁLIDA");
            }
        } while (opcion != 5);
    }
}
