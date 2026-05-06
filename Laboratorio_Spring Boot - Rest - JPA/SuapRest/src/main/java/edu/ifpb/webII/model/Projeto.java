package edu.ifpb.webII.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
@Entity
public class Projeto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;
    private String nome;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String status;

    @ManyToOne
    @JoinColumn(name = "coordenador_matricula")
    private Professor coordenador;

    @JsonIgnore
    @ManyToMany(mappedBy = "projetos")
    private List<Aluno> alunos;
}