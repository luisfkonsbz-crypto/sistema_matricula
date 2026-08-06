package br.edu.ifms.matricula.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import br.edu.ifms.matricula.entity.Matricula;
import br.edu.ifms.matricula.service.MatriculaService;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaService service;

    public MatriculaController(MatriculaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Matricula> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Matricula buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Matricula salvar(@RequestBody Matricula matricula) {
        return service.salvar(matricula);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

}