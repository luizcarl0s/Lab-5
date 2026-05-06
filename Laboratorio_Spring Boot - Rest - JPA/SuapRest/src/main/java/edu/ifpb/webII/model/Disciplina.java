package edu.ifpb.webII.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
public class Disciplina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;
    private String nome;
    private Integer cargaHoraria;

    @ManyToOne
    @JoinColumn(name = "curso_codigo")
    private Curso curso;

    @ManyToOne
    @JoinColumn(name = "professor_matricula")
    private Professor professor;

    @JsonIgnore
    @OneToMany(mappedBy = "disciplina")
    private List<MatriculaDisciplina> matriculas;
}