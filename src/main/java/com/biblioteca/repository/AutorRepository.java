package com.biblioteca.repository;

import com.biblioteca.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Repositório JPA para operações de banco de dados da entidade Autor.
@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {

    // Busca autores pelo nome (case-insensitive)
    List<Autor> findByNomeContainingIgnoreCase(String nome);

    // Busca autores pela nacionalidade
    List<Autor> findByNacionalidade(String nacionalidade);
 }