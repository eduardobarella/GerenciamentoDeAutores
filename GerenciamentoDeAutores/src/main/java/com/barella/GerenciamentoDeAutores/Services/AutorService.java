package com.barella.GerenciamentoDeAutores.Services;

import com.barella.GerenciamentoDeAutores.Models.AutorModel;
import com.barella.GerenciamentoDeAutores.Repositories.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    @Autowired
    private AutorRepository autorRepository;

    //Delete
    public void deletarAutor(Long id) {
        autorRepository.deleteById(id);
    }
    //buscar - get por id
    public AutorModel buscarAutor(Long id) {
        return autorRepository.findById(id).orElseThrow();
    }
    //listar - get
    public List<AutorModel> listarAutores() {
        return  autorRepository.findAll();
    }
    //criar - post
    public AutorModel criarAutor(AutorModel autor) {
        return autorRepository.save(autor);
    }
    //put - atualizar
    public AutorModel atualizarAutor(AutorModel autor, Long id) {
        AutorModel requeste = autorRepository.findById(id).orElseThrow();
        requeste.setNome(autor.getNome());
        requeste.setDataNascimento(autor.getDataNascimento());
        requeste.setNacionalidade(autor.getNacionalidade());
        return  autorRepository.save(requeste);
    }
}
