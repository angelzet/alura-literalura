package com.desafio.literalura.aluraliteralura;

import com.desafio.literalura.model.Book;
import com.desafio.literalura.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class BuscadorDeLibrosCLI implements CommandLineRunner {

    private final BookRepository bookRepository;

    @Autowired
    public BuscadorDeLibrosCLI(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        boolean salir = false;

        System.out.println("========================================");
        System.out.println("   BÚSQUEDA INTERACTIVA DE LIBROS       ");
        System.out.println("========================================");

        while (!salir) {
            System.out.println("\nSelecciona un filtro de búsqueda:");
            System.out.println("A - Por nombre del autor");
            System.out.println("B - Por fecha de nacimiento del autor (Año)");
            System.out.println("C - Por nombre del libro");
            System.out.println("X - Salir del buscador");
            System.out.print("Opción: ");

            String opcion = teclado.nextLine().toUpperCase();

            switch (opcion) {
                case "A" -> buscarPorAutor(teclado);
                case "B" -> buscarPorAnioNacimiento(teclado);
                case "C" -> buscarPorNombreLibro(teclado);
                case "X" -> salir = true;
                default -> System.out.println("¡Opción inválida! Intenta con A, B, C o X.");
            }
        }
    }

    private void buscarPorAutor(Scanner teclado) {
        System.out.print("Ingresa el nombre del autor: ");
        String nombre = teclado.nextLine();
        List<Book> libros = bookRepository.findByAuthorNameContainingIgnoreCase(nombre);
        mostrarResultados(libros);
    }

    private void buscarPorAnioNacimiento(Scanner teclado) {
        System.out.print("Ingresa el año de nacimiento del autor (Ej: 1809): ");
        try {
            int anio = Integer.parseInt(teclado.nextLine());
            List<Book> libros = bookRepository.findByAuthorBirthYear(anio);
            mostrarResultados(libros);
        } catch (NumberFormatException e) {
            System.out.println("Debes ingresar un número válido.");
        }
    }

    private void buscarPorNombreLibro(Scanner teclado) {
        System.out.print("Ingresa parte del título del libro: ");
        String titulo = teclado.nextLine();
        List<Book> libros = bookRepository.findByTitleContainingIgnoreCase(titulo);
        mostrarResultados(libros);
    }

    private void mostrarResultados(List<Book> libros) {
        if (libros.isEmpty()) {
            System.out.println("-> No se encontraron libros con ese criterio.\n");
        } else {
            System.out.println("-> Se encontraron " + libros.size() + " libros:");
            libros.forEach(b ->
                    System.out.println("   - " + b.getTitle() + " (Autor: " + (b.getAuthor() != null ? b.getAuthor().getName() : "Desconocido") + ")")
            );
            System.out.println();
        }
    }
}
