package edu.ifpb.webII.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class MatriculaDisciplina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String periodo;

    @ManyToOne
    @JoinColumn(name = "aluno_matricula")
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "disciplina_codigo")
    private Disciplina disciplina;
}