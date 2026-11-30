package com.example.ufcgram.model;

//Imports

import com.example.ufcgram.service.Consulta;
import java.util.ArrayList;

public class Feed {
    private Usuario usuarioSessao;
    private ArrayList<Usuario> usuariosRecomendados = new ArrayList<>();
    private ArrayList<Publicacao> publicacoesRecomendadas = new ArrayList<>();

    //Construtor sem parâmetro:

    public Feed() {
    }

    //Construtor com parâmetro:

    public Feed(Usuario usuarioSessao) {
        this.usuarioSessao = usuarioSessao;
        recomendarUsuario();
    }

    public void recomendarUsuario(){
         usuariosRecomendados = new Consulta().recomendarContas(usuarioSessao.getMatricula());
    }

    public Usuario consultarUsuarioPorMatriucula(int matricula) { return new Consulta().buscarContaPorMatricula(matricula);}
    public ArrayList<Usuario> consultarUsuarioPorNome(String nome) { return new Consulta().buscarContaPorNome(nome);}
    public ArrayList<Usuario> getUsuariosRecomendados() { return  usuariosRecomendados; }

    //Pedir ao Service as publicações recomendadas (guarda em postsRecomendados e retorna a lista)

    public ArrayList<Publicacao> recomendarPublicacoes() {
        Consulta service = new Consulta();
        publicacoesRecomendadas = service.recomendarPublicacoes(usuarioSessao.getMatricula());
        return publicacoesRecomendadas;
    }

    //Getters

    public int getMatriculaUsuario() {
        return usuarioSessao.getMatricula();
    }
    public ArrayList<Usuario> getContasRecomendados() {
        return usuariosRecomendados;
    }
    public ArrayList<Publicacao> getPostsRecomendados() {
        return publicacoesRecomendadas;
    }

    //Setters

    public void setContasRecomendados(ArrayList<Usuario> usuariosRecomendados) {
        this.usuariosRecomendados = usuariosRecomendados;
    }
    public void setPostsRecomendados(ArrayList<Publicacao> publicacaoRecomendadas) {
        this.publicacoesRecomendadas = publicacaoRecomendadas;
    }

}
