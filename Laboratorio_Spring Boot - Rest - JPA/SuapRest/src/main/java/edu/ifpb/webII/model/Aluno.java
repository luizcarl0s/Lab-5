package edu.ifpb.webII.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long matricula;
    private String nome;

    @Embedded
    private Endereco endereco;

    @ManyToOne
    @JoinColumn(name = "curso_codigo")
    private Curso curso;

    @ManyToMany
    @JoinTable(name = "aluno_projeto",
        joinColumns = @JoinColumn(name = "aluno_matricula"),
        inverseJoinColumns = @JoinColumn(name = "projeto_codigo"))
    private List<Projeto> projetos;

    @JsonIgnore
    @OneToMany(mappedBy = "aluno")
    private List<MatriculaDisciplina> matriculasDisciplina;
}