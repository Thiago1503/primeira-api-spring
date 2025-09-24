package com.thiago.mineracaodedados.controller.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="alunos")
public class AlunoEntity {
    @Id
    private int id; 
    @Column(name="nome_do_aluno")
    private String nome;
}
