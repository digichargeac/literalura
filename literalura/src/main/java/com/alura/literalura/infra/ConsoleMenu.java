package com.alura.literalura.infra;

import com.alura.literalura.exceptions.AutorNaoEncontradoException;
import com.alura.literalura.exceptions.LivroNaoEncontradoException;
import com.alura.literalura.service.EstatisticaService;
import com.alura.literalura.service.LivroService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleMenu {

    private final LivroService livroService;
    private final EstatisticaService estatisticaService;
    private final Scanner scanner = new Scanner(System.in);

    // ✅ Construtor corrigido (nome igual ao da classe)
    public ConsoleMenu(LivroService livroService,
                       EstatisticaService estatisticaService) {
        this.livroService = livroService;
        this.estatisticaService = estatisticaService;
    }

    public void exibirMenu() {

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== LITERALURA =====");
            System.out.println("1 - Buscar livro por título");
            System.out.println("2 - Listar todos os livros");
            System.out.println("3 - Listar autores vivos em determinado ano");
            System.out.println("4 - Top 10 livros mais baixados");
            System.out.println("5 - Estatísticas de downloads");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {

                opcao = scanner.nextInt();
                scanner.nextLine(); // limpa buffer

                switch (opcao) {

                    case 1 -> buscarLivro();
                    case 2 -> listarLivros();
                    case 3 -> listarAutoresVivos();
                    case 4 -> top10Livros();
                    case 5 -> estatisticasDownloads();
                    case 0 -> System.out.println("Encerrando aplicação...");
                    default -> System.out.println("Opção inválida!");
                }

            } catch (Exception e) {
                System.out.println("Erro: entrada inválida.");
                scanner.nextLine();
            }
        }
    }

    private void buscarLivro() {
        try {
            System.out.print("Digite o título do livro: ");
            String titulo = scanner.nextLine();

            var livro = livroService.buscarLivroPorTitulo(titulo);

            System.out.println("\nLivro encontrado e salvo:");
            System.out.println(livro);

        } catch (LivroNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }
    }

    private void listarLivros() {
        try {
            livroService.listarTodosLivros()
                    .forEach(System.out::println);

        } catch (LivroNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }
    }

    // ✅ Método corrigido para usar método existente no service
    private void listarAutoresVivos() {
        try {
            System.out.print("Digite o ano: ");
            int ano = scanner.nextInt();
            scanner.nextLine();

            estatisticaService.listarAutoresVivosEmAno(ano)
                    .forEach(System.out::println);

        } catch (AutorNaoEncontradoException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Ano inválido.");
            scanner.nextLine();
        }
    }

    private void top10Livros() {
        try {
            estatisticaService.top10LivrosMaisBaixados()
                    .forEach(System.out::println);

        } catch (LivroNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }
    }

    private void estatisticasDownloads() {
        try {
            var stats = estatisticaService.gerarEstatisticasDownloads();

            System.out.println("\n===== Estatísticas =====");
            System.out.println("Total: " + stats.getCount());
            System.out.println("Soma: " + stats.getSum());
            System.out.println("Média: " + stats.getAverage());
            System.out.println("Máximo: " + stats.getMax());
            System.out.println("Mínimo: " + stats.getMin());

        } catch (LivroNaoEncontradoException e) {
            System.out.println(e.getMessage());
        }
    }
}