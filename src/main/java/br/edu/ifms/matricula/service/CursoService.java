package br.edu.ifms.matricula.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifms.matricula.entity.Curso;
import br.edu.ifms.matricula.repository.CursoRepository;

@Service
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    public List<Curso> listar() {
        return repository.findAll();
    }

    public Curso buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Curso salvar(Curso curso) {
        return repository.save(curso);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

}