package com.example.ufcgram.model;

//Import

import java.time.LocalDateTime;

//Classe Mãe InteracaoPublicacao: dados comuns a uma curtida e a um comentário.
//Curtida e Comentario herdam esta classe.

public class InteracaoPublicacao {
    protected LocalDateTime dataHoraInteracao;
    protected int matriculaUsuario;
    protected int idPublicacao;

    //Construtor sem parâmetro:

    public InteracaoPublicacao() {
    }

    //Construtor para criar uma interação nova (a data é definida ao salvar):

    public InteracaoPublicacao(int matriculaUsuario) {
        this.matriculaUsuario = matriculaUsuario;
    }

    //Construtor para montar uma interação que veio do banco de dados:

    public InteracaoPublicacao(int matriculaUsuario, int idPublicacao, LocalDateTime dataHoraInteracao) {
        this.matriculaUsuario = matriculaUsuario;
        this.idPublicacao = idPublicacao;
        this.dataHoraInteracao = dataHoraInteracao;
    }

    //Getters

    public LocalDateTime getDataHoraInteracao() {
        return dataHoraInteracao;
    }
    public int getMatriculaUsuario() {
        return matriculaUsuario;
    }
    public int getIdPublicacao() {
        return idPublicacao;
    }

    //Setters

    public void setDataHoraInteracao(LocalDateTime dataHoraInteracao) {
        this.dataHoraInteracao = dataHoraInteracao;
    }
    public void setMatriculaUsuario(int matriculaUsuario) {
        this.matriculaUsuario = matriculaUsuario;
    }
    public void setIdPublicacao(int idPublicacao) {
        this.idPublicacao = idPublicacao;
    }
}