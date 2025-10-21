package br.itb.projeto.app.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import br.itb.projeto.app.model.entity.Evento;
import br.itb.projeto.app.model.repository.EventoRepository;
import br.itb.projeto.app.model.repository.PresencaRepository;
import jakarta.transaction.Transactional;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;
    private final PresencaRepository presencaRepository;

    public EventoService(EventoRepository eventoRepository, PresencaRepository presencaRepository) {
        this.eventoRepository = eventoRepository;
        this.presencaRepository = presencaRepository;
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
    
    @Transactional
    public Evento create(MultipartFile file, Evento evento) {
        
        if (file != null && file.getSize() > 0) {
            try {
                evento.setFoto(file.getBytes());
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            evento.setFoto(null);
        }
        
        evento.setCep("06420150");
        evento.setNumero("138");
        evento.setComplemento("ITB - Brasilio Flores de Azevedo");
        
        evento.setDataCadastro(LocalDateTime.now());
        evento.setStatusEvento("ATIVO");
        
        return eventoRepository.save(evento);
    }

    @Transactional
    public Evento alterar(MultipartFile file, long id, Evento evento) {
        Optional<Evento> _evento = eventoRepository.findById(id);

        if (_evento.isPresent()) {
            Evento eventoAtualizado = _evento.get();
            
            eventoAtualizado.setNome(evento.getNome());
            eventoAtualizado.setLocalEvento(evento.getLocalEvento());
            eventoAtualizado.setDataEvento(evento.getDataEvento());
            eventoAtualizado.setHoraEvento(evento.getHoraEvento());
            eventoAtualizado.setPeriodo(evento.getPeriodo());
            eventoAtualizado.setPrecoEntrada(evento.getPrecoEntrada());
            
            eventoAtualizado.setTotalParticipantes(evento.getTotalParticipantes());
            eventoAtualizado.setCategoria(evento.getCategoria());
            
            if (file != null && file.getSize() > 0) {
                try {
                    eventoAtualizado.setFoto(file.getBytes());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } 

            return eventoRepository.save(eventoAtualizado);
        }
        return null;
    }

    @Transactional
    public boolean delete(Long id) {
        Optional<Evento> evento = eventoRepository.findById(id);
        if (evento.isPresent()) {
            // Primeiro deletar todas as presenças do evento
            presencaRepository.deleteByEventoId(id);
            // Depois deletar o evento
            eventoRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
