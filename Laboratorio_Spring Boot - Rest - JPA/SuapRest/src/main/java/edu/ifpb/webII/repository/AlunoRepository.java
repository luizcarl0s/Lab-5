package edu.ifpb.webII.repository;

import edu.ifpb.webII.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AlunoRepository extends JpaRepository<Aluno, Long> {}