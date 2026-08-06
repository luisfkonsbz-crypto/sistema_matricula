package br.edu.ifms.matricula.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifms.matricula.entity.Curso;

public interface CursoRepository extends JpaRepository<Curso,Long>{

}
