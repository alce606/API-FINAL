package br.itb.projeto.app.service;
 
import java.time.LocalDateTime;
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
        Optional<Presenca> presencaExistente = presencaRepository
            .findByUsuarioAndEventoAndStatusPresenca(presenca.getUsuario(), presenca.getEvento(), "ATIVO");
 
        if (presencaExistente.isPresent()) {
            return presencaExistente.get(); 
        }
 
        presenca.setDataCadastro(LocalDateTime.now());
        presenca.setStatusPresenca("ATIVO");
 
        return presencaRepository.save(presenca);
    }
 
    @Transactional
    public Presenca cancelarPresenca(Long id) {
        Optional<Presenca> presencaOpt = presencaRepository.findById(id);
 
        if (presencaOpt.isPresent()) {
            Presenca presenca = presencaOpt.get();
 
            if ("CANCELADO".equals(presenca.getStatusPresenca())) {
                return presenca;
            }
 
            presenca.setStatusPresenca("CANCELADO");
            presenca.setDataCancelamento(LocalDateTime.now());
            return presencaRepository.save(presenca);
        }
 
        return null;
    }
 
    @Transactional
    public boolean deletarPresenca(Long id) {
        Optional<Presenca> presencaOpt = presencaRepository.findById(id);
 
        if (presencaOpt.isPresent()) {
            presencaRepository.deleteById(id);
            return true;
        }
 
        return false;
    }
}