package br.itb.projeto.app.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.itb.projeto.app.model.entity.Mensagem;

public interface MensagemRepository extends JpaRepository<Mensagem, Long> {
}
