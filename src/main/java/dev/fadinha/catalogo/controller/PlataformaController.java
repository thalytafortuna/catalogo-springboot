package dev.fadinha.catalogo.controller;

import dev.fadinha.catalogo.entity.Plataforma;
import dev.fadinha.catalogo.service.PlataformaService;
import org.springframework.beans.factory.annotation.Autowired;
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
        boolean plataformaEncontrada = service.deletar(id);
        if(plataformaEncontrada){
            return ResponseEntity.ok("Plataforma deletada com sucesso");
        }
        return ResponseEntity.notFound().build();
    }


    @PostMapping("/salvar")
    public ResponseEntity salvar(@RequestBody Plataforma plataforma){
        if(plataforma.getId() != null){
            return ResponseEntity.badRequest().build();
        }
        service.criar(plataforma);
        return ResponseEntity.ok("Dados salvos com sucesso!");

    }

    @PutMapping("/alterar")
    public ResponseEntity alterar(@RequestParam("id") Long id , @RequestBody Plataforma plataforma){
        plataforma.setId(id);
        if(service.alterar(plataforma)){
            return ResponseEntity.ok("Alteração realizada!");
        }
        return ResponseEntity.notFound().build();
    }

}
