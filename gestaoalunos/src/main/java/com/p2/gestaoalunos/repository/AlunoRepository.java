package com.p2.gestaoalunos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.p2.gestaoalunos.model.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}