package com.example.ufcgram.model;

//Imports

import com.example.ufcgram.service.CadastroInteracao;
import com.example.ufcgram.service.Consulta;
import java.time.LocalDateTime;

//Classe Comentario: comentário de um usuário em uma publicação.

public class Comentario extends InteracaoPublicacao implements Divulgacao {
    private int idComentario;
    private String texto;
    private LocalDateTime dataHoraInteracao;
    private Publicacao publicacao;

    //Construtor sem parâmetro:

    public Comentario() {
        super();
    }

    //Construtor para criar um comentário novo:

    public Comentario(int matriculaUsuario, String texto, Publicacao publicacao) {
        super(matriculaUsuario);
        this.texto = texto;
        this.publicacao = publicacao;
    }

    //Construtor para um comentário que veio do banco de dados:

    public Comentario(int idComentario,  int matriculaUsuario, int idPublicacao, LocalDateTime dataHoraInteracao, String texto) {
        super(matriculaUsuario, idPublicacao, dataHoraInteracao);
        this.idComentario = idComentario;
        this.texto = texto;
    }

    //Interface:

    @Override
    public void divulgar(){
        idPublicacao = publicacao.getIdPublicacao();
        //Passar o comentário para o Service, que valida e salva
        CadastroInteracao service = new CadastroInteracao();
        service.comentar(this);
        //Se o Service nao lancou erro, atualiza a lista de comentários da publicação
        new Consulta().carregarInteracoes(publicacao);
    }

    @Override
    public void editarDivulgacao(){
        idPublicacao = publicacao.getIdPublicacao();
        //Passa o comentário para o Service, que valida e atualiza
        CadastroInteracao service = new CadastroInteracao();
        service.editarComentario(this);
        //Se o Service nao lancou erro, atualiza o texto do comentário na lista da publicação
        for (Comentario comentario : publicacao.getComentarios()) {
            if (comentario.getIdComentario() == idComentario) {
                comentario.setTexto(texto);
            }
        }
    }

    @Override
    public Publicacao excluirDivulgacao(){
        idPublicacao = publicacao.getIdPublicacao();
        //Passa o comentário para o Service, que valida e remove
        CadastroInteracao service = new CadastroInteracao();
        service.removerComentario(this);
        //Se o Service nao lancou erro, retira o comentário da lista e retorna a publicação atualizada
        publicacao.getComentarios().removeIf(comentario -> comentario.getIdComentario() == idComentario);
        return publicacao;
    }

    //Getters

    public int getIdComentario() {
        return idComentario;
    }
    public String getTexto() {
        return texto;
    }
    public Publicacao getPublicacao() { return publicacao; }

    //Setters

    public void setIdComentario(int idComentario) {
        this.idComentario = idComentario;
    }
    public void setTexto(String texto) {
        this.texto = texto;
    }
    public void setPublicacao(Publicacao publicacao) { this.publicacao = publicacao; }
}