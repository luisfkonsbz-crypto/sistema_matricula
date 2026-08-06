package br.edu.ifms.matricula.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifms.matricula.entity.Matricula;
import br.edu.ifms.matricula.repository.MatriculaRepository;

@Service
public class MatriculaService {

    private final MatriculaRepository repository;

    public MatriculaService(MatriculaRepository repository) {
        this.repository = repository;
    }

    public List<Matricula> listar() {
        return repository.findAll();
    }

    public Matricula buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Matricula salvar(Matricula matricula) {
        return repository.save(matricula);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }

}