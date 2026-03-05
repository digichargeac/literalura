package com.alura.literalura.repository;

import com.alura.literalura.domain.entity.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {

    // ==========================================
    // 🔎 Buscar autor por nome
    // ==========================================
    Optional<Autor> findByNomeContainingIgnoreCase(String nome);

    // ==========================================
    // 📅 Autores vivos em determinado ano
    // (anoNascimento <= ano AND anoFalecimento >= ano)
    // ==========================================
    List<Autor> findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(
            Integer anoNascimento,
            Integer anoFalecimento
    );

    // ==========================================
    // 📈 Buscar autores por intervalo de nascimento
    // ==========================================
    List<Autor> findByAnoNascimentoBetween(Integer inicio, Integer fim);

    // ==========================================
    // ⚰ Buscar autores falecidos antes de determinado ano
    // ==========================================
    List<Autor> findByAnoFalecimentoLessThan(Integer ano);

}