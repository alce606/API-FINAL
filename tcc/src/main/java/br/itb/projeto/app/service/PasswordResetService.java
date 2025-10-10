package br.itb.projeto.app.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.itb.projeto.app.model.entity.PasswordResetToken;
import br.itb.projeto.app.model.repository.PasswordResetTokenRepository;

@Service
public class PasswordResetService {

    @Autowired
    private PasswordResetTokenRepository tokenRepo;

    @Autowired
    private EmailService emailService;

    public void solicitarReset(String email) {
        tokenRepo.deleteByEmail(email); // limpa tokens antigos

        String token = UUID.randomUUID().toString();
        LocalDateTime expiration = LocalDateTime.now().plusMinutes(15);

        PasswordResetToken resetToken = new PasswordResetToken();
        resetToken.setEmail(email);
        resetToken.setToken(token);
        resetToken.setExpiration(expiration);
        tokenRepo.save(resetToken);

        String mensagem = "Seu código de recuperação é: " + token;
        emailService.enviarEmail(email, "Recuperação de Senha", mensagem);
    }

    public boolean validarToken(String token) {
        return tokenRepo.findByToken(token)
            .filter(t -> t.getExpiration().isAfter(LocalDateTime.now()))
            .isPresent();
    }

    public void redefinirSenha(String token, String novaSenha) {
        PasswordResetToken resetToken = tokenRepo.findByToken(token)
            .orElseThrow(() -> new RuntimeException("Token inválido"));

        if (resetToken.getExpiration().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token expirado");
        }

        // Aqui você atualiza a senha do usuário (ex: via UserRepository)
        // user.setSenha(criptografar(novaSenha));

        tokenRepo.delete(resetToken); // invalida o token
    }
}
