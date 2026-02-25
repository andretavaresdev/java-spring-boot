package com.tavares.school.models;

import jakarta.persistence.*;

@Entity
@Table(name = "tbAluno")
public class AlunoModel {

    @Id // Cria a chave primária no banco
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String matricula;
    private String endereco;

    public AlunoModel(Long id, String nome, String matricula, String endereco) {
        this.id = id;
        this.nome = nome;
        this.matricula = matricula;
        this.endereco = endereco;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
