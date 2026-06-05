package com.biblioteca.repository;

import com.biblioteca.model.Editora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Repositório JPA para operações de banco de dados da entidade Editora.
@Repository
public interface EditoraRepository extends JpaRepository<Editora, Long> {

    // Busca editoras pelo nome (case-insensitive)
    List<Editora> findByNomeContainingIgnoreCase(String nome);

    // Busca editoras pela cidade
    List<Editora> findByCidade(String cidade);
}