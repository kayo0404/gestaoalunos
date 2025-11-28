package com.p2.gestaoalunos.controller;

import com.p2.gestaoalunos.model.Aluno;
import com.p2.gestaoalunos.repository.AlunoRepository;
import com.p2.gestaoalunos.repository.CursoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AlunoController {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @GetMapping("/alunos")
    public String listarAlunos(Model model) {
        model.addAttribute("alunos", alunoRepository.findAll());
        return "alunos/listaAluno"; 
    }

    @GetMapping("/alunos/novo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("aluno", new Aluno());
        model.addAttribute("cursos", cursoRepository.findAll());
        return "alunos/formAluno"; 
    }

    @PostMapping("/alunos")
    public String salvarAluno(@Valid Aluno aluno) {
        alunoRepository.save(aluno);
        return "redirect:/alunos";
    }
}
