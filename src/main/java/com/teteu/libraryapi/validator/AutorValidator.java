package com.teteu.libraryapi.validator;

import com.teteu.libraryapi.exceptions.RegistroDuplicado;
import com.teteu.libraryapi.model.Autor;
import com.teteu.libraryapi.repository.AutorRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AutorValidator {
    private final AutorRepository autorRepository;

    public AutorValidator(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public void validate(Autor autor) {
        if (existeAutorCadastrado(autor)){
            throw new RegistroDuplicado("Autor já cadastrado");
        }

    }

    private boolean existeAutorCadastrado(Autor autor) {
        Optional<Autor> autorEcontrado = autorRepository.findByNomeAndDataNascimentoAndNacionalidade(
                autor.getNome(), autor.getDataNascimento(), autor.getNacionalidade()
        );
        if (autor.getId() == null){
            return autorEcontrado.isPresent();
        }
        return autor.getId().equals(autorEcontrado.get().getId()) && autorEcontrado.isPresent();

    }
}
