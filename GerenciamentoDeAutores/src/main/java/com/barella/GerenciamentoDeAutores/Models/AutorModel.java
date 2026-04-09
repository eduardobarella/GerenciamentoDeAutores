package com.barella.GerenciamentoDeAutores.Models;

import com.barella.GerenciamentoDeAutores.Enums.AutorEnum;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "tb_autor")
public class AutorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome_autor")
    private String nome;
    @Column(name = "nascionalidade_autor")
    private String nacionalidade;
    @Column(name = "nasc_atuor")
    private LocalDate dataNascimento;
    private AutorEnum autorEnum;

    public AutorModel() {
    }

    public AutorEnum getAutorEnum() {
        return autorEnum;
    }

    public void setAutorEnum(AutorEnum autorEnum) {
        this.autorEnum = autorEnum;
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

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}
