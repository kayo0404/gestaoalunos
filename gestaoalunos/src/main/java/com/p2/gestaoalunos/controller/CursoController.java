package com.p2.gestaoalunos.controller;

import com.p2.gestaoalunos.model.Curso;
import com.p2.gestaoalunos.repository.CursoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CursoController {

    @Autowired
    private CursoRepository cursoRepository;

    @GetMapping("/cursos")
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoRepository.findAll());
        return "cursos/listaCurso"; 
    }

    @GetMapping("/cursos/novo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("curso", new Curso());
        return "cursos/formCurso"; 
    }

    @PostMapping("/cursos")
    public String salvarCurso(@Valid Curso curso) {
        cursoRepository.save(curso);
        return "redirect:/cursos";
    }
}

