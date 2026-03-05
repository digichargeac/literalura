package com.alura.literalura.domain.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LivroDTO(
        String title,
        @JsonAlias("languages") List<String> idiomas,
        @JsonAlias("download_count") Integer downloads,
        @JsonAlias("authors") List<AutorDTO> autores
) {}