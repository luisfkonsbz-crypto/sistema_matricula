package br.edu.ifms.matricula.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import br.edu.ifms.matricula.entity.Curso;
import br.edu.ifms.matricula.service.CursoService;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService service;

    public CursoController(CursoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Curso> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Curso buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Curso salvar(@RequestBody Curso curso) {
        return service.salvar(curso);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

}