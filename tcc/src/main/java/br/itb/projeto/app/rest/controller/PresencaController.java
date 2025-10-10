package br.itb.projeto.app.rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.itb.projeto.app.model.entity.Presenca;
import br.itb.projeto.app.rest.exception.ResourceNotFoundException;
import br.itb.projeto.app.service.PresencaService;

@RestController
@RequestMapping("/presenca")
public class PresencaController {

    private final PresencaService presencaService;

    public PresencaController(PresencaService presencaService) {
        this.presencaService = presencaService;
    }

    @GetMapping("/test")
    public String getTest() {
        return "Olá, Presença!";
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<Presenca> findById(@PathVariable long id){
        Presenca presenca = presencaService.findById(id);
        if(presenca != null) {
            return new ResponseEntity<>(presenca, HttpStatus.OK);
        } else {
            throw new ResourceNotFoundException("Presença não encontrada!");
        }
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Presenca>> findAll(){
        List<Presenca> presencas = presencaService.findAll();
        return new ResponseEntity<>(presencas, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Presenca presenca) {
        Presenca _presenca = presencaService.save(presenca);
        return ResponseEntity.ok().body("Presença cadastrada com sucesso!");
    }
    

}
