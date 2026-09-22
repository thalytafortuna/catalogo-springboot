package dev.fadinha.catalogo.service;

import dev.fadinha.catalogo.entity.Plataforma;
import dev.fadinha.catalogo.repository.PlataformaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlataformaService {

    @Autowired
    private PlataformaRepository repository;

    public List<Plataforma> buscarTodos(){
        List<Plataforma> listaPlataforma = repository.findAll();
        return listaPlataforma;
    }

    public Plataforma salvar(Plataforma plataforma){
        Plataforma salvo = repository.save(plataforma);
        return salvo;
    }

    public Plataforma buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void deletar(Plataforma plataforma){
        repository.delete(plataforma);

    }

    public boolean nomeExistente(String nome){
        return repository.existsByNomeIgnoreCase(nome);
    }
}
