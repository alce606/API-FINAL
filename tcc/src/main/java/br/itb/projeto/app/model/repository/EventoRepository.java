package br.itb.projeto.app.model.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.itb.projeto.app.model.entity.Evento;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
	
	// Este método é opcional, pois JpaRepository já fornece findById
	Optional<Evento> findById(Long id);

}
