package dev.fadinha.catalogo.controller;

import dev.fadinha.catalogo.entity.Plataforma;
import dev.fadinha.catalogo.service.PlataformaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plataforma")
@CrossOrigin(origins = "*")

public class PlataformaController {

    @Autowired
    private PlataformaService service;

    @GetMapping("/buscar-todos")
    public ResponseEntity buscarTodos(){
        List<Plataforma> listaPlataformas = service.buscarTodos();
        return ResponseEntity.ok(listaPlataformas);
    }

    @GetMapping("/buscar")
    public ResponseEntity buscar(@RequestParam("id") Long id){
        Plataforma plataforma = service.buscar(id);
        if(plataforma == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(plataforma);

    }

    @DeleteMapping("/deletar")
    public ResponseEntity deletar(@RequestParam("id") Long id){
        Plataforma buscada = service.buscar(id);
        if(buscada == null){
            return ResponseEntity.notFound().build();
        }
        service.deletar(buscada);
        return ResponseEntity.ok(buscada);
    }


    @PostMapping("/salvar")
    public ResponseEntity salvar(@RequestBody Plataforma plataforma){
        if(plataforma.getId() != null){
            return ResponseEntity.badRequest().build();
        }
        if(service.nomeExistente(plataforma.getNome())){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        Plataforma salva = service.salvar(plataforma);
        return ResponseEntity.ok(salva);

    }

    @PutMapping("/alterar")
    public ResponseEntity alterar(@RequestParam("id") Long id , @RequestBody Plataforma plataforma){
        plataforma.setId(id);
        Plataforma buscada = service.buscar(id);
        if(buscada == null){
            return ResponseEntity.notFound().build();
        }
        Plataforma alterada = service.salvar(plataforma);
        return ResponseEntity.ok(alterada);
    }

}
