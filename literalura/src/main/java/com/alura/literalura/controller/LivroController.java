package com.alura.literalura.controller;

import com.alura.literalura.domain.entity.Livro;
import com.alura.literalura.service.EstatisticaService;
import com.alura.literalura.service.LivroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;
    private final EstatisticaService estatisticaService;

    // ✅ Injeção por construtor (melhor prática)
    public LivroController(LivroService livroService,
                           EstatisticaService estatisticaService) {
        this.livroService = livroService;
        this.estatisticaService = estatisticaService;
    }

    // ✅ Buscar livro por título (já salva internamente se for a lógica do service)
    @PostMapping("/buscar")
    public Livro buscarESalvar(@RequestParam String titulo) {
        return livroService.buscarLivroPorTitulo(titulo);
    }

    // ✅ Listar todos
    @GetMapping
    public List<Livro> listarTodos() {
        return livroService.listarTodosLivros();
    }

    // ✅ Listar por idioma
    @GetMapping("/idioma/{idioma}")
    public List<Livro> listarPorIdioma(@PathVariable String idioma) {
        return livroService.listarPorIdioma(idioma);
    }

    // ✅ Top 10 (agora pertence ao EstatisticaService)
    @GetMapping("/top10")
    public List<Livro> top10() {
        return estatisticaService.top10LivrosMaisBaixados();
    }
}