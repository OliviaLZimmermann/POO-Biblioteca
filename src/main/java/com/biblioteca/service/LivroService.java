package com.biblioteca.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblioteca.model.Autor;
import com.biblioteca.model.Editora;
import com.biblioteca.model.Livro;
import com.biblioteca.repository.AutorRepository;
import com.biblioteca.repository.EditoraRepository;
import com.biblioteca.repository.LivroRepository;

// Serviço responsável pela lógica de negócio da entidade Livro.
@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private EditoraRepository editoraRepository;

    // Retorna todos os livros cadastrados
    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    // Busca um livro por ID
    public Optional<Livro> buscarPorId(Long id) {
        return livroRepository.findById(id);
    }

    // Salva um novo livro, validando autor e editora
    public Livro salvar(Livro livro) {
        Autor autor = autorRepository.findById(livro.getAutor().getId())
                .orElseThrow(() -> new RuntimeException("Autor não encontrado com id: " + livro.getAutor().getId()));

        Editora editora = editoraRepository.findById(livro.getEditora().getId())
                .orElseThrow(() -> new RuntimeException("Editora não encontrada com id: " + livro.getEditora().getId()));

        livro.setAutor(autor);
        livro.setEditora(editora);

        return livroRepository.save(livro);
    }

    // Atualiza um livro existente
    public Livro atualizar(Long id, Livro livroAtualizado) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado com id: " + id));

        livro.setTitulo(livroAtualizado.getTitulo());
        livro.setIsbn(livroAtualizado.getIsbn());
        livro.setAnoDePublicacao(livroAtualizado.getAnoDePublicacao());
        livro.setNumeroDePaginas(livroAtualizado.getNumeroDePaginas());
        livro.setGenero(livroAtualizado.getGenero());

        if (livroAtualizado.getAutor() != null) {
            Autor autor = autorRepository.findById(livroAtualizado.getAutor().getId())
                    .orElseThrow(() -> new RuntimeException("Autor não encontrado"));
            livro.setAutor(autor);
        }

        if (livroAtualizado.getEditora() != null) {
            Editora editora = editoraRepository.findById(livroAtualizado.getEditora().getId())
                    .orElseThrow(() -> new RuntimeException("Editora não encontrada"));
            livro.setEditora(editora);
        }

        return livroRepository.save(livro);
    }

    // Remove um livro por ID
    public void deletar(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new RuntimeException("Livro não encontrado com id: " + id);
        }
        livroRepository.deleteById(id);
    }
}