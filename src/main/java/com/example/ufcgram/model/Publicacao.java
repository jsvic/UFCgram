package com.example.ufcgram.model;

//Imports

import com.example.ufcgram.service.CadastroPublicacao;
import com.example.ufcgram.service.Consulta;

import java.time.LocalDateTime;
import java.util.ArrayList;

//Classe Abstrata Publicacao
//PublicacaoTexto e PublicacaoEvento herdam esta classe.

public abstract class Publicacao implements Divulgacao {
    protected int idPublicacao;
    private String tipo;
    protected int matriculaCriador;
    protected LocalDateTime dataHoraCriacao;
    protected ArrayList<Comentario> comentarios = new ArrayList<>();
    protected ArrayList<Curtida> curtidas = new ArrayList<>();

    //Construtor sem parâmetro:

    public Publicacao() {
    }

    //Construtor usado ao criar uma publicação nova (o id e a data também são definidos ao salvar):

    public Publicacao(int matriculaCriador) {
        this.matriculaCriador = matriculaCriador;
    }

    //Construtor usado para montar uma publicação que veio do banco de dados:

    public Publicacao(int idPublicacao, String tipo, int matriculaCriador, LocalDateTime dataHoraCriacao) {
        this.idPublicacao = idPublicacao;
        this.tipo = tipo;
        this.matriculaCriador = matriculaCriador;
        this.dataHoraCriacao = dataHoraCriacao;
    }

    //Implementação da interface Divulgacao

    @Override
    public abstract void divulgar();

    @Override
    public abstract void editarDivulgacao();

    @Override
    public Publicacao excluirDivulgacao(){
        CadastroPublicacao service = new CadastroPublicacao();
        service.excluirPublicacao(idPublicacao, matriculaCriador);
        return null;
    }

    //Retornar a quantidade de comentários associados à publicação.

    public int totalComentarios() {
        new Consulta().carregarInteracoes(this);
        return comentarios.size();
    }

    //Retornar a quantidade de curtidas associadas à publicação.

    public int totalCurtidas() {
        new Consulta().carregarInteracoes(this);
        return curtidas.size();
    }

    //Retornar true se o usuário já curtiu

    public boolean verificarCurtida(Usuario usuario) {
        for (Curtida curtida : curtidas) {
            if (curtida.getMatriculaUsuario() == usuario.getMatricula()) {
                return true;
            }
        }
        return false;
    }

    //Getters

    public int getIdPublicacao() {
        return idPublicacao;
    }

    public String getTipo() {
        return tipo;
    }

    public int getMatriculaCriador() {
        return matriculaCriador;
    }
    public LocalDateTime getDataHoraCriacao() {
        return dataHoraCriacao;
    }
    public ArrayList<Comentario> getComentarios() {
        return comentarios;
    }
    public ArrayList<Curtida> getCurtidas() {
        return curtidas;
    }

    //Setters

    public void setIdPublicacao(int idPublicacao) {
        this.idPublicacao = idPublicacao;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public void setMatriculaCriador(int matriculaCriador) {
        this.matriculaCriador = matriculaCriador;
    }
    public void setDataHoraCriacao(LocalDateTime dataHoraCriacao) {
        this.dataHoraCriacao = dataHoraCriacao;
    }
    public void setComentarios(ArrayList<Comentario> comentarios) {
        this.comentarios = comentarios;
    }
    public void setCurtidas(ArrayList<Curtida> curtidas) {
        this.curtidas = curtidas;
    }
}
