package com.alura.literalura.service;

import com.alura.literalura.dto.AutorDTO;
import com.alura.literalura.dto.LibroDTO;
import com.alura.literalura.dto.LibroResponse;
import com.alura.literalura.model.Autor;
import com.alura.literalura.model.Libro;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;
    private final GutendexService gutendexService;

    public LibroService(LibroRepository libroRepository,
                        AutorRepository autorRepository,
                        GutendexService gutendexService) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
        this.gutendexService = gutendexService;
    }

    public void buscarYRegistrarLibro(String titulo) {
        // Verifica si ya existe
        Optional<Libro> libroExistente = libroRepository.findByTituloIgnoreCase(titulo);
        if (libroExistente.isPresent()) {
            System.out.println("El libro ya está registrado.");
            return;
        }

        Optional<LibroResponse> respuesta = gutendexService.buscarLibroPorTitulo(titulo);
        if (respuesta.isEmpty() || respuesta.get().getResults().isEmpty()) {
            System.out.println("El libro no fue encontrado en la API.");
            return;
        }

        LibroDTO dto = respuesta.get().getResults().get(0);

        if (dto.getAuthors().isEmpty()) {
            System.out.println("El libro no tiene autores válidos, no se puede registrar.");
            return;
        }

        AutorDTO autorDTO = dto.getAuthors().get(0);
        String nombreAutor = autorDTO.getName();

        // Buscar o crear autor
        Autor autor = autorRepository.findByNombreIgnoreCase(nombreAutor)
                .orElseGet(() -> new Autor(
                        autorDTO.getName(),
                        autorDTO.getBirth_year(),
                        autorDTO.getDeath_year()
                ));

        // Crear y guardar libro
        Libro libro = new Libro(
                dto.getTitle(),
                dto.getLanguages().isEmpty() ? "Desconocido" : dto.getLanguages().get(0),
                dto.getDownload_count(),
                autor
        );

        autor.agregarLibro(libro);
        autorRepository.save(autor);

        System.out.println("Libro registrado exitosamente:");
        System.out.println(libro);
    }

    public void listarLibros() {
        List<Libro> libros = libroRepository.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            libros.forEach(System.out::println);
        }
    }

    public void listarAutores() {
        List<Autor> autores = autorRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
        } else {
            autores.forEach(System.out::println);
        }
    }

    public void listarAutoresVivosEn(int año) {
        List<Autor> autores = autorRepository.findByAñoNacimientoLessThanEqualAndAñoMuerteGreaterThanEqual(año, año);
        if (autores.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
        } else {
            autores.forEach(System.out::println);
        }
    }

    public void listarLibrosPorIdioma(String idioma) {
        List<Libro> libros = libroRepository.findByIdiomaIgnoreCase(idioma);
        if (libros.isEmpty()) {
            System.out.println("No se encontraron libros en el idioma especificado.");
        } else {
            libros.forEach(System.out::println);
        }
    }
}
