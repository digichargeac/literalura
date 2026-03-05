package com.alura.literalura.service;

import com.alura.literalura.domain.dto.GutendexLivroDTO;
import com.alura.literalura.domain.dto.GutendexResponseDTO;
import com.alura.literalura.domain.entity.Autor;
import com.alura.literalura.domain.entity.Livro;
import com.alura.literalura.exceptions.LivroNaoEncontradoException;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final GutendexService gutendexService;

    public LivroService(LivroRepository livroRepository,
                        AutorRepository autorRepository,
                        GutendexService gutendexService) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.gutendexService = gutendexService;
    }

    public Livro buscarLivroPorTitulo(String titulo) {

        GutendexResponseDTO response =
                gutendexService.buscarLivroPorTitulo(titulo);

        if (response.results() == null || response.results().isEmpty()) {
            throw new LivroNaoEncontradoException("Livro não encontrado na API.");
        }

        GutendexLivroDTO dto = response.results().get(0);

        Optional<Livro> livroExistente =
                livroRepository.findByTituloContainingIgnoreCase(dto.title());

        if (livroExistente.isPresent()) {
            return livroExistente.get();
        }

        Autor autor = null;

        if (!dto.authors().isEmpty()) {
            var autorDTO = dto.authors().get(0);

            Autor novoAutor = new Autor(
                    autorDTO.name(),
                    autorDTO.birthYear(),
                    autorDTO.deathYear()
            );

            autor = autorRepository
                    .findByNomeContainingIgnoreCase(novoAutor.getNome())
                    .orElseGet(() -> autorRepository.save(novoAutor));
        }

        Livro livro = new Livro(
                dto.title(),
                dto.languages().isEmpty() ? "desconhecido" : dto.languages().get(0),
                dto.downloadCount().intValue(),
                autor
        );

        return livroRepository.save(livro);
    }

    public List<Livro> listarTodosLivros() {
        return livroRepository.findAll();
    }

    public List<Livro> listarPorIdioma(String idioma) {
        return livroRepository.findByIdiomaIgnoreCase(idioma);
    }

    public List<Livro> top10() {
        return livroRepository.findTop10ByOrderByDownloadsDesc();
    }
}