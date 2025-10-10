package br.itb.projeto.app.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.itb.projeto.app.service.EmailService;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/enviar")
    public String enviar() {
        emailService.enviarEmail("destinatario@email.com", "Assunto do Email", "Conteúdo do email.");
        return "Email enviado com sucesso!";
    }
}

