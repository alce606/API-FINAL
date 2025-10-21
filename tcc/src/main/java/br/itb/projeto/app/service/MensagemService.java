package br.itb.projeto.app.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.itb.projeto.app.model.entity.Mensagem;
import br.itb.projeto.app.model.repository.MensagemRepository;

@Service
public class MensagemService {

    private final MensagemRepository mensagemRepository;

    public MensagemService(MensagemRepository mensagemRepository) {
        this.mensagemRepository = mensagemRepository;
    }

    public Mensagem findById(long id) {
        return mensagemRepository.findById(id).orElse(null);
    }

    public List<Mensagem> findAll() {
        return mensagemRepository.findAll();
    }

    @Transactional
    public Mensagem save(Mensagem mensagem) {
        return mensagemRepository.save(mensagem);
    }

    @Transactional
    public void deleteById(long id) {
        if (mensagemRepository.existsById(id)) {
            mensagemRepository.deleteById(id);
        }
    }

    @Transactional
    public Mensagem update(long id, Mensagem novaMensagem) {
        return mensagemRepository.findById(id).map(mensagem -> {
            mensagem.setNome(novaMensagem.getNome());
            mensagem.setEmail(novaMensagem.getEmail());
            mensagem.setTelefone(novaMensagem.getTelefone());
            mensagem.setTexto(novaMensagem.getTexto());
            mensagem.setStatusMensagem(novaMensagem.getStatusMensagem());
            mensagem.setDataMensagem(novaMensagem.getDataMensagem());
            mensagem.setUsuario(novaMensagem.getUsuario());
            mensagem.setResposta(novaMensagem.getResposta());
            mensagem.setDataResposta(LocalDateTime.now());
            return mensagemRepository.save(mensagem);
        }).orElse(null);
    }
}
