package br.edu.ifms.matricula.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifms.matricula.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno,Long>{
	
}