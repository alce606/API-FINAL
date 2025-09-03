package br.itb.projeto.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import br.itb.projeto.app.model.entity.Presenca;
import br.itb.projeto.app.model.repository.PresencaRepository;

@Service
public class PresencaService {

    private final PresencaRepository presencaRepository;

    public PresencaService(PresencaRepository presencaRepository) {
        this.presencaRepository = presencaRepository;
    }

    public Presenca findById(long id) {
        Optional<Presenca> presenca = presencaRepository.findById(id);
        return presenca.orElse(null);
    }

    public List<Presenca> findAll() {
        return presencaRepository.findAll();
    }

    @Transactional
    public Presenca save(Presenca presenca) {
        return presencaRepository.save(presenca);
    }
}
