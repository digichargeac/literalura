package com.alura.literalura.domain.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GutendexLivroDTO(

        @JsonAlias("title")
        String title,

        @JsonAlias("authors")
        List<GutendexAutorDTO> authors,

        @JsonAlias("languages")
        List<String> languages,

        @JsonAlias("download_count")
        Double downloadCount

) {
}