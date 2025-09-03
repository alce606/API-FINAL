package br.itb.projeto.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import br.itb.projeto.app.model.entity.Mensagem;
import br.itb.projeto.app.model.repository.MensagemRepository;

@Service
public class MensagemService {

    private final MensagemRepository mensagemRepository;

    public MensagemService(MensagemRepository mensagemRepository) {
        this.mensagemRepository = mensagemRepository;
    }

    public Mensagem findById(long id) {
        Optional<Mensagem> mensagem = mensagemRepository.findById(id);
        return mensagem.orElse(null);
    }

    public List<Mensagem> findAll() {
        return mensagemRepository.findAll();
    }

    @Transactional
    public Mensagem save(Mensagem mensagem) {
        return mensagemRepository.save(mensagem);
    }
}
