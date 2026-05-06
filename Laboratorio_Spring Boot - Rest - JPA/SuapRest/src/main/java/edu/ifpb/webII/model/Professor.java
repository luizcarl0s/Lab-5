package edu.ifpb.webII.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long matricula;
    private String nome;
    private String area;

    @ManyToOne
    @JoinColumn(name = "curso_codigo")
    private Curso curso;

    @JsonIgnore
    @OneToMany(mappedBy = "coordenador")
    private List<Projeto> projetosCoordenados;

    @JsonIgnore
    @OneToMany(mappedBy = "professor")
    private List<Disciplina> disciplinas;
}