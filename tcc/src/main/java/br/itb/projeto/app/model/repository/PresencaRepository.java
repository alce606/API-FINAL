package br.itb.projeto.app.model.repository;
 
import java.util.Optional;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
import br.itb.projeto.app.model.entity.Evento;
import br.itb.projeto.app.model.entity.Presenca;
import br.itb.projeto.app.model.entity.Usuario;
 
@Repository
public interface PresencaRepository extends JpaRepository<Presenca, Long> {
	Optional<Presenca> findByUsuarioAndEventoAndStatusPresenca(Usuario usuario, Evento evento, String status);
 
 
}