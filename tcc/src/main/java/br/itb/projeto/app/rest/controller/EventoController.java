package br.itb.projeto.app.rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.itb.projeto.app.model.entity.Evento;
import br.itb.projeto.app.rest.exception.ResourceNotFoundException;
import br.itb.projeto.app.service.EventoService;

@RestController
@RequestMapping("/evento")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping("/test")
    public String getTest() {
        return "Olá, Evento!";
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<Evento> findById(@PathVariable long id){
        Evento evento = eventoService.findById(id);
        if(evento != null) {
            return new ResponseEntity<>(evento, HttpStatus.OK);
        } else {
            throw new ResourceNotFoundException("Evento não encontrado!");
        }
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Evento>> findAll(){
        List<Evento> eventos = eventoService.findAll();
        return new ResponseEntity<>(eventos, HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Evento evento) {
        Evento _evento = eventoService.save(evento);
        return ResponseEntity.ok().body("Evento cadastrado com sucesso!");
    }
}
