package com.teteu.libraryapi.service;

import com.teteu.libraryapi.exceptions.OperacaoNaoPermitidaException;
import com.teteu.libraryapi.model.Autor;
import com.teteu.libraryapi.repository.AutorRepository;
import com.teteu.libraryapi.repository.LivroRepository;
import com.teteu.libraryapi.validator.AutorValidator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AutorService {

    private AutorRepository autorRepository;
    private final AutorValidator autorValidator;
    private final LivroRepository livroRepository;

    public AutorService(AutorRepository autorRepository, AutorValidator autorValidator, LivroRepository livroRepository) {
        this.autorRepository = autorRepository;
        this.autorValidator = autorValidator;
        this.livroRepository = livroRepository;
    }

    public Autor save(Autor autor) {
        autorValidator.validate(autor);
        return autorRepository.save(autor);
    }

    public void atualizar (Autor autor) {
        if (autor.getId() == null) {
            throw new IllegalArgumentException("erro");
        }
        autorValidator.validate(autor);
        autorRepository.save(autor);
    }

    public Optional<Autor> findById(UUID id) {
        return autorRepository.findById(id);
    }

    public void deletar(Autor autor) {
        if(possuiLivro(autor)){
            throw new OperacaoNaoPermitidaException("Não pode excluir! Autor possui livros cadastrados!");
        }
        autorRepository.delete(autor);
    }

    public List<Autor> pesquisa(String nome, String nacionalidade) {
        if (nome!=null && nacionalidade!=null) {
            return autorRepository.findByNomeAndNacionalidade(nome, nacionalidade);
        }
        if (nome !=null){
            return autorRepository.findByNome(nome);
        }
        if (nacionalidade !=null){
            return autorRepository.findByNacionalidade(nacionalidade);
        }
        return autorRepository.findAll();
    }

    public boolean possuiLivro(Autor autor) {
        return livroRepository.existsByAutor(autor);
    }
}
