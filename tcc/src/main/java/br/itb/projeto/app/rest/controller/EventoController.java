package br.itb.projeto.app.rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.itb.projeto.app.model.entity.Evento;
import br.itb.projeto.app.rest.exception.ResourceNotFoundException;
import br.itb.projeto.app.rest.response.MessageResponse;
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
    
    @PostMapping("/create")
    public ResponseEntity<?> create(
            @RequestParam(required = false) MultipartFile file,
            @ModelAttribute Evento evento) {

        eventoService.create(file, evento);

        return ResponseEntity.ok()
                .body(new MessageResponse("Evento cadastrado com sucesso!"));
    }
    
    @PutMapping("/alterar/{id}")
    public ResponseEntity<?> alterar(
            @PathVariable Long id,
            @RequestParam(required = false) MultipartFile file,
            @ModelAttribute Evento evento) {

        eventoService.alterar(file, id, evento);

        return ResponseEntity.ok()
                .body(new MessageResponse("Evento alterado com sucesso!"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        boolean deleted = eventoService.delete(id);
        if (deleted) {
            return ResponseEntity.ok().body(new MessageResponse("Evento deletado com sucesso!"));
        } else {
            throw new ResourceNotFoundException("Evento não encontrado para exclusão!");
        }
    }
}
