package br.itb.projeto.app.rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.itb.projeto.app.model.entity.Categoria;
import br.itb.projeto.app.rest.exception.ResourceNotFoundException;
import br.itb.projeto.app.service.CategoriaService;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping("/test")
    public String getTest() {
        return "Olá, Categoria!";
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<Categoria> findById(@PathVariable long id){
        Categoria categoria = categoriaService.findById(id);
        if(categoria != null) {
            return new ResponseEntity<>(categoria, HttpStatus.OK);
        } else {
            throw new ResourceNotFoundException("Categoria não encontrada!");
        }
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Categoria>> findAll(){
        List<Categoria> categorias = categoriaService.findAll();
        return new ResponseEntity<>(categorias, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Categoria categoria) {
        Categoria _categoria = categoriaService.save(categoria);
        return ResponseEntity.ok().body("Categoria cadastrada com sucesso!");
    }
}
