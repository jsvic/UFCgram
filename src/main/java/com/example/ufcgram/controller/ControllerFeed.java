package com.example.ufcgram.controller;

import com.example.ufcgram.model.Feed;
import com.example.ufcgram.model.Usuario;
import javafx.fxml.FXML;

import java.io.IOException;

public class ControllerFeed {
    // controller para a tela do feed

    private Usuario usuarioSessao;// objeto do usuario que esta logado

    @FXML private ControllerHeaderFeed headerFeedController; // recupera o controller do elemeno header
    @FXML private ControllerNavBar navBarController; // recupera o controller do elemento navbar
    @FXML private ControllerMainFeed mainFeedController; // recupera o controller da listagem dos posts recomendados
    @FXML private ControllerUsuario usuarioController; // recupera o controller da tela do perfil
    @FXML private ControllerMensagem mensagemController; // recupera o controller do componente mensagem
    @FXML private ControllerCriarPublicacao createPostController; // recupera o controller da tela do criar post
    @FXML private ControllerModalDeletarPost modalExcluirController; // recupera o controller do modal de excluir post
    @FXML private ControllerModalEditarPost modalEditarController; // recupera o controller do modal de editar post
    @FXML private ControllerModalComentarios modalComentariosController; // recuperar o controller dos comentarios

    public void setContaSessao(Usuario usuarioSessao) throws IOException {
        // recebe o usuario em sessao

        this.usuarioSessao = usuarioSessao;
        headerFeedController.setContaSessao(usuarioSessao); // insere o usuario sessao no controller do header

        navBarController.setContaSessao(usuarioSessao); // insere o usaurio em sessao no controller do navbar
        navBarController.setMainFeedController(mainFeedController); // insere o controller da lista dos posts recomendados no controller do navbar
        navBarController.setContaController(usuarioController); // insere o controller da tela do perfil no controller do navbar
        navBarController.setCreatePostController(createPostController); // insere o controller do criar post no controller do navbar
        usuarioController.setControllerModals(modalExcluirController, modalEditarController, modalComentariosController, navBarController, mensagemController); // adiciona os controller para o controller da tela de perfil
        mainFeedController.setControllerModals(modalExcluirController, modalEditarController, modalComentariosController, navBarController, mensagemController); // adiciona os controllers necessarios no controller da listagem dos posts recomendados
        mainFeedController.setContaSessao(usuarioSessao); // adiciona o usuario em sessao no controller da listagem dos posts recomendados
        createPostController.setControllers(navBarController, mensagemController); // insere o controller para o controller da tela de criar post

        mainFeedController.abrir(); // abre a listagem dos posts recomendados por padrao
    }

    public void abrirMensagemLogin() {
        // cria a mensagem para o usuario
        mensagemController.exibir("Bem Vindo!", "Login realizado com sucesso.", "accent"); // mensagem para o usuario para retornar o login realizado
    }
}