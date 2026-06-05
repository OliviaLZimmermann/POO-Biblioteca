package com.biblioteca.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblioteca.model.Autor;
import com.biblioteca.repository.AutorRepository;

// Serviço responsável pela lógica de negócio da entidade Autor.
@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    // Retorna todos os autores cadastrados
    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    // Busca um autor por ID
    public Optional<Autor> buscarPorId(Long id) {
        return autorRepository.findById(id);
    }

    // Salva um novo autor
    public Autor salvar(Autor autor) {
        return autorRepository.save(autor);
    }

    // Atualiza um autor existente
    public Autor atualizar(Long id, Autor autorAtualizado) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor não encontrado com id: " + id));

        autor.setNome(autorAtualizado.getNome());
        autor.setNacionalidade(autorAtualizado.getNacionalidade());
        autor.setBiografia(autorAtualizado.getBiografia());

        return autorRepository.save(autor);
    }

    // Remove um autor por ID
    public void deletar(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new RuntimeException("Autor não encontrado com id: " + id);
        }
        autorRepository.deleteById(id);
    }
}