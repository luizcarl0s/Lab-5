package edu.ifpb.webII.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;
    private String nome;
    private String area;

    @JsonIgnore
    @OneToMany(mappedBy = "curso")
    private List<Aluno> alunos;

    @JsonIgnore
    @OneToMany(mappedBy = "curso")
    private List<Professor> professores;

    @JsonIgnore
    @OneToMany(mappedBy = "curso")
    private List<Disciplina> disciplinas;
}