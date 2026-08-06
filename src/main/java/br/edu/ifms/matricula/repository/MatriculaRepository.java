package br.edu.ifms.matricula.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifms.matricula.entity.Matricula;

public interface MatriculaRepository extends JpaRepository<Matricula,Long> {

}
