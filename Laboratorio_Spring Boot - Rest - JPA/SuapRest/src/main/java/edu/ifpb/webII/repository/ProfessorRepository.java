package edu.ifpb.webII.repository;

import edu.ifpb.webII.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProfessorRepository extends JpaRepository<Professor, Long> {}