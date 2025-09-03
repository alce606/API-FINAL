package br.itb.projeto.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import br.itb.projeto.app.model.entity.Evento;
import br.itb.projeto.app.model.repository.EventoRepository;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    public Evento findById(long id) {
        Optional<Evento> evento = eventoRepository.findById(id);
        return evento.orElse(null);
    }

    public List<Evento> findAll() {
        return eventoRepository.findAll();
    }

    @Transactional
    public Evento save(Evento evento) {
        return eventoRepository.save(evento);
    }
}
