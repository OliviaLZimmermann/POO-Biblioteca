package com.biblioteca.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblioteca.model.Editora;
import com.biblioteca.repository.EditoraRepository;

// Serviço responsável pela lógica de negócio da entidade Editora.
@Service
public class EditoraService {

    @Autowired
    private EditoraRepository editoraRepository;

    // Retorna todas as editoras cadastradas
    public List<Editora> listarTodas() {
        return editoraRepository.findAll();
    }

    // Busca uma editora por ID
    public Optional<Editora> buscarPorId(Long id) {
        return editoraRepository.findById(id);
    }

    // Salva uma nova editora
    public Editora salvar(Editora editora) {
        return editoraRepository.save(editora);
    }

    // Atualiza uma editora existente
    public Editora atualizar(Long id, Editora editoraAtualizada) {
        Editora editora = editoraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Editora não encontrada com id: " + id));

        editora.setNome(editoraAtualizada.getNome());
        editora.setCidade(editoraAtualizada.getCidade());
        editora.setAnoDeFundacao(editoraAtualizada.getAnoDeFundacao());

        return editoraRepository.save(editora);
    }

    // Remove uma editora por ID
    public void deletar(Long id) {
        if (!editoraRepository.existsById(id)) {
            throw new RuntimeException("Editora não encontrada com id: " + id);
        }
        editoraRepository.deleteById(id);
    }
}
