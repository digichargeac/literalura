package com.alura.literalura.service;

import com.alura.literalura.domain.dto.GutendexResponseDTO;
import com.alura.literalura.exceptions.ApiConsultaException;
import com.alura.literalura.exceptions.ConversaoJsonException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Service
public class GutendexService {

    private static final String URL_BASE = "https://gutendex.com/books/?search=";

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public GutendexService(ObjectMapper objectMapper) {
        this.httpClient = HttpClient.newHttpClient();
        this.objectMapper = objectMapper;
    }

    public GutendexResponseDTO buscarLivroPorTitulo(String titulo) {

        try {

            String tituloCodificado =
                    URLEncoder.encode(titulo, StandardCharsets.UTF_8);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_BASE + tituloCodificado))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    httpClient.send(request,
                            HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new ApiConsultaException(
                        "Erro na API Gutendex. Status: " + response.statusCode());
            }

            try {
                return objectMapper.readValue(
                        response.body(),
                        GutendexResponseDTO.class
                );
            } catch (IOException e) {
                throw new ConversaoJsonException(
                        "Erro ao converter JSON da API Gutendex.", e);
            }

        } catch (IOException | InterruptedException e) {
            throw new ApiConsultaException(
                    "Erro de comunicação com a API Gutendex.", e);
        }
    }
}