package com.p2.gestaoalunos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.p2.gestaoalunos.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {

}