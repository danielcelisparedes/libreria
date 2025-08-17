package com.alura.literalura.app;

import com.alura.literalura.service.LibroService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class MenuPrincipal {

    private final Scanner scanner = new Scanner(System.in);
    private final LibroService libroService;

    public MenuPrincipal(LibroService libroService) {
        this.libroService = libroService;
    }

    public void mostrarMenu() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n===== Catálogo LiterAlura =====");
            System.out.println("1. Buscar y registrar un libro por título");
            System.out.println("2. Listar libros registrados");
            System.out.println("3. Listar autores registrados");
            System.out.println("4. Listar autores vivos en un año");
            System.out.println("5. Listar libros por idioma");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> buscarLibro();
                case 2 -> libroService.listarLibros();
                case 3 -> libroService.listarAutores();
                case 4 -> autoresVivosPorAño();
                case 5 -> librosPorIdioma();
                case 0 -> System.out.println("Saliendo... ¡Hasta luego!");
                default -> System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
    }

    private void buscarLibro() {
        System.out.print("Ingrese el título del libro a buscar: ");
        String titulo = scanner.nextLine();
        libroService.buscarYRegistrarLibro(titulo);
    }

    private void autoresVivosPorAño() {
        System.out.print("Ingrese el año a consultar: ");
        try {
            int año = Integer.parseInt(scanner.nextLine());
            libroService.listarAutoresVivosEn(año);
        } catch (NumberFormatException e) {
            System.out.println("Año inválido.");
        }
    }

    private void librosPorIdioma() {
        System.out.print("Ingrese el código del idioma (ES, EN, FR, PT): ");
        String idioma = scanner.nextLine();
        libroService.listarLibrosPorIdioma(idioma);
    }
}
