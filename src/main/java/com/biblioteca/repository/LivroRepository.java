package com.biblioteca.repository;

import com.biblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// Repositório JPA para operações de banco de dados da entidade Livro.
@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

    // Busca livros pelo título (case-insensitive)
    List<Livro> findByTituloContainingIgnoreCase(String titulo);

    // Busca livro pelo ISBN
    Optional<Livro> findByIsbn(String isbn);

    // Busca livros de um determinado autor
    List<Livro> findByAutorId(Long autorId);

    // Busca livros de uma determinada editora
    List<Livro> findByEditoraId(Long editoraId);
}
