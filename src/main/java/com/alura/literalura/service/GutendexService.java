package com.alura.literalura.service;

import com.alura.literalura.dto.LibroResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Service
public class GutendexService {

    private static final String API_URL = "https://gutendex.com/books/?search=";

    private final RestTemplate restTemplate;

    public GutendexService() {
        this.restTemplate = new RestTemplate();
    }

    public Optional<LibroResponse> buscarLibroPorTitulo(String titulo) {
        String url = API_URL + titulo.replace(" ", "+");

        try {
            var respuesta = restTemplate.getForObject(url, LibroResponse.class);
            if (respuesta != null && !respuesta.results().isEmpty()) {
                return Optional.of(respuesta);
            }
        } catch (Exception e) {
            System.out.println("Error al consultar la API de Gutendex: " + e.getMessage());
        }

        return Optional.empty();
    }
}

