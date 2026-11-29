package com.example.ufcgram.controller;

import com.example.ufcgram.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class ControllerHeaderFeed {
    // Controller para o componente header da tela do feed

    private Usuario usuarioSessao; // usuario em sessao

    public void setContaSessao(Usuario usuarioSessao) {
        // recebe o usuario em sessao
        this.usuarioSessao = usuarioSessao;
    }

    @FXML
    public void abrirConfiguracao(ActionEvent event) throws IOException {
        // metodo para mudar a pagina para Configuracao da conta

        FXMLLoader loader = new FXMLLoader(getClass().getResource(
                "/com/example/ufcgram/view/viewConfiguracao.fxml"
        )
        ); // Abre o arquivo FXMl

        Parent root = loader.load(); // carrega o FXML

        ControllerConfiguracao controller = loader.getController(); // Pega o Controller do FXML
        controller.setContaSessao(usuarioSessao); // Passa o objeto Conta para o Controller

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow(); // Recupera a janela atual

        stage.getScene().setRoot(root); // Adicionar o FXMl à janela atual
    }

    @FXML
    public void abrirFeed(MouseEvent mouseEvent) throws IOException {
        // metodo para abrir a pagina principal ao clicar no logo

        FXMLLoader loader = new FXMLLoader(getClass().getResource(
                "/com/example/ufcgram/view/viewFeed.fxml"
        )
        ); // Abre o arquivo FXMl

        Parent root = loader.load(); // carrega o arquivo fxml

        ControllerFeed controller = loader.getController(); // Pega o Controller do FXML
        controller.setContaSessao(usuarioSessao); // Passa o objeto Conta para o Controller

        Stage stage = (Stage) ((Node) mouseEvent.getSource())
                .getScene()
                .getWindow(); // recupera a janela atual

        stage.getScene().setRoot(root); // Adicionar o FXMl à janela atual
    }
}
