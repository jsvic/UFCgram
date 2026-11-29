package com.example.ufcgram.controller;

import com.example.ufcgram.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class ControllerLogin {
    // Classe para a pagina de login

    @FXML
    private Spinner<Integer> inMatr; // Referencia o campo matricula
    @FXML
    private PasswordField inSenha; // Referencia o campo senha

    @FXML
    private ControllerMensagem mensagemController; // Cria um objeto para o Controller do Message

    private final Usuario usuario = new Usuario(); // Cria um objeto do model Conta

    @FXML
    public void initialize() {
        // Função que executa toda vez que a view executa

        inMatr.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        100000,       // Mínimo
                        999999, // Máximo
                        100000 // Valor padrão

                )
        );
    }

    public void abrirMesagemCadastro() {
        // Caso a tela de login seja aberta apos a criacao de um conta, é adiciona uma mensagem de confirmacao da criacao da conta

        mensagemController.exibir("Conta Criada", "Cadastro feito com sucesso.", "accent");
    }

    public void abrirMensagemExcluir() {
        // Caso a tela de login seja aberta apos a excluir
        mensagemController.exibir("Conta Excluida", "Conta deletada com sucesso.", "accent");
    }

    public void abrirMensagemSair() {
        // Caso a tela de login seja aberta apos a sair
        mensagemController.exibir("Sessão Encerrada", "Conta encerrada com sucesso.", "accent");
    }

    @FXML
    public void limpar() {
        // Metodo chamada ao clicar no botao "limpar"

        inMatr.getValueFactory().setValue(100000); // Retoma o valor do campo matricula ao valor inicial
        inSenha.setText(""); // Retoma o valor do campo senha ao valor inicial
    }

    @FXML
    public void abrirCadastro(ActionEvent event) throws IOException {
        // Redireciona para a tela de cadastro

        Parent root = FXMLLoader.load(
                getClass().getResource(
                        "/com/example/ufcgram/view/viewCadastroPessoais.fxml"
                )
        ); // Recupera o arquivo FXML

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow(); // Obtem a janela atual

        stage.getScene().setRoot(root); // Insere o FXML na fanela atual
    }

    @FXML
    public void abrirFeed(ActionEvent event, Usuario usuario) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(
                "/com/example/ufcgram/view/viewFeed.fxml"
        )
        ); // Recupera o arquivo FXML

        Parent root = loader.load(); // Carrega o arquivo FXML

        ControllerFeed controller = loader.getController(); // Pega o Controller do FXML
        controller.setContaSessao(usuario); // Passa o objeto Conta para o Controller
        controller.abrirMensagemLogin(); // Abre uma mensagem para informar que o login foi feito

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow(); // Obtem a janela atual

        stage.getScene().setRoot(root); // Adicionar o FXMl à janela
    }

    @FXML
    public void fazerLogin(ActionEvent event) {
        // A função chama contaSessao para validar o login e, caso retorne true, redireciona para o Feed, caso de false, apresentará mensagem de erro + label de erro

        String senha;
        int matr;
        Usuario usuarioSessao;

        matr = inMatr.getValue(); // Valor do campo matricula
        senha = inSenha.getText(); // Valor do campo senha

        usuario.setMatricula(matr); // Inserindo a matrícula no objeto Conta
        usuario.setSenha(senha); // Inserindo a senha no objeto Conta

        try {
            usuarioSessao = usuario.fazerLogin(); // Chamando o metodo de criar conta
            abrirFeed(event, usuarioSessao); // Caso a matricula e a senha estejam corretas, é redirecionado para a tela do Feed
        } catch (Exception e) {
            String mensagemErro = e.getMessage(); // Obtem a mensagem de erro

            if (mensagemErro == null || mensagemErro.isBlank()) {
                mensagemErro = "Ocorreu um erro inesperado durante o login."; // Caso nao seja um erro personalizado
            }

            mensagemController.exibir(
                    "Erro no Login",
                    mensagemErro,
                    "danger"
            ); // Chama o componente mensagem e adiciona as informacoes de erro no login
        }
    }
}