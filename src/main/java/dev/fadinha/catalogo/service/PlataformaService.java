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

    public Plataforma criar(Plataforma plataforma){
        //Aqui eu crio uma nova plataforma
        Plataforma criar = repository.save(plataforma);
        return criar;
    }

    public Plataforma buscar(Long id){
        Optional<Plataforma> opt = repository.findById(id);
        return opt.orElse(null);
    }

    public boolean alterar(Plataforma plataforma){
        if(buscar(plataforma.getId()) == null){
            return false;
        }
        repository.save(plataforma);
        return true;
    }

    public boolean deletar(Long id){
        Plataforma plataforma = buscar(id);
        if(plataforma == null){
            return false;
        }
        repository.delete(plataforma);
        return true;


    }
}
