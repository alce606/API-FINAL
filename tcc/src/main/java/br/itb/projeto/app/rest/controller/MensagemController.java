package br.itb.projeto.app.rest.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.itb.projeto.app.model.entity.Mensagem;
import br.itb.projeto.app.service.MensagemService;

@RestController
@RequestMapping("/mensagem")
@CrossOrigin(origins = "*")
public class MensagemController {

    private final MensagemService mensagemService;

    public MensagemController(MensagemService mensagemService) {
        this.mensagemService = mensagemService;
    }

    @GetMapping("/findAll")
    public List<Mensagem> findAll() {
        return mensagemService.findAll();
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<Mensagem> findById(@PathVariable long id) {
        Mensagem mensagem = mensagemService.findById(id);
        return mensagem != null ? ResponseEntity.ok(mensagem) : ResponseEntity.notFound().build();
    }

    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody Mensagem mensagem) {
        mensagemService.save(mensagem);
        return ResponseEntity.ok("Mensagem enviada com sucesso!");
    }

    @PutMapping("/responder/{id}")
    public ResponseEntity<Mensagem> update(@PathVariable long id, @RequestBody Mensagem mensagem) {
    	System.out.println(mensagem);
        Mensagem atualizada = mensagemService.update(id, mensagem);
        return atualizada != null ? ResponseEntity.ok(atualizada) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        mensagemService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
