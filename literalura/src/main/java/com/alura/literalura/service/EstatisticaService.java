package com.alura.literalura.service;

import com.alura.literalura.domain.entity.Autor;
import com.alura.literalura.domain.entity.Livro;
import com.alura.literalura.exceptions.AutorNaoEncontradoException;
import com.alura.literalura.exceptions.LivroNaoEncontradoException;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class EstatisticaService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public EstatisticaService(LivroRepository livroRepository,
                              AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public DoubleSummaryStatistics gerarEstatisticasDownloads() {

        List<Livro> livros = livroRepository.findAll();

        if (livros.isEmpty()) {
            throw new LivroNaoEncontradoException(
                    "Nenhum livro cadastrado para gerar estatísticas.");
        }

        return livros.stream()
                .mapToDouble(Livro::getDownloads)
                .summaryStatistics();
    }

    public List<Livro> top10LivrosMaisBaixados() {

        List<Livro> livros =
                livroRepository.findTop10ByOrderByDownloadsDesc();

        if (livros.isEmpty()) {
            throw new LivroNaoEncontradoException(
                    "Nenhum livro encontrado para ranking.");
        }

        return livros;
    }

    public List<Autor> listarAutoresVivosEmAno(int ano) {

        List<Autor> autores =
                autorRepository.findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(ano, ano);

        if (autores.isEmpty()) {
            throw new AutorNaoEncontradoException(
                    "Nenhum autor encontrado vivo no ano: " + ano);
        }

        return autores;
    }
}