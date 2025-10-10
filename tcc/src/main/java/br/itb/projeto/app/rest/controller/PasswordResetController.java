package br.itb.projeto.app.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.itb.projeto.app.service.PasswordResetService;

@RestController
@RequestMapping("/senha")
public class PasswordResetController {

    @Autowired
    private PasswordResetService resetService;

    @PostMapping("/solicitar")
    public ResponseEntity<?> solicitar(@RequestParam String email) {
        resetService.solicitarReset(email);
        return ResponseEntity.ok("Código enviado para o e-mail.");
    }

    @PostMapping("/validar")
    public ResponseEntity<?> validar(@RequestParam String token) {
        boolean valido = resetService.validarToken(token);
        return ResponseEntity.ok(valido ? "Token válido" : "Token inválido ou expirado");
    }

    @PostMapping("/redefinir")
    public ResponseEntity<?> redefinir(@RequestParam String token, @RequestParam String novaSenha) {
        resetService.redefinirSenha(token, novaSenha);
        return ResponseEntity.ok("Senha redefinida com sucesso.");
    }
}
