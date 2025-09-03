package br.itb.projeto.app.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.itb.projeto.app.model.entity.Presenca;

@Repository
public interface PresencaRepository extends JpaRepository<Presenca, Long> {

}
