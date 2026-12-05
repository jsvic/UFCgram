package com.example.ufcgram.controller;

import atlantafx.base.controls.ModalPane;
import atlantafx.base.layout.ModalBox;
import com.example.ufcgram.model.Publicacao;
import com.example.ufcgram.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.CheckBox;
import javafx.stage.Stage;

import java.io.IOException;

public class ControllerModalDeletarPost {

    @FXML
    private ModalPane modalPane; // Referencia o fundo do modal
    @FXML private ModalBox modalBox; // Referencia o conteudo do modal

    //Controller do componente Mensagem
    @FXML private ControllerMensagem mensagemController;

    private Publicacao publicacao;

    @FXML public void initialize() {
        // Metodo que executa assim que o FXMl é iniciado

        modalBox.setOnClose((e) -> modalPane.hide());
    }

    public void setPublicacao(Publicacao publicacao) { this.publicacao = publicacao; }
    public void setControllers(ControllerMensagem mensagemController) {
        this.mensagemController = mensagemController;
    }

    @FXML public void abrirModal() {
        // Metodo chamado pelo botao excluir Post

        modalPane.show(modalBox);
    }

    @FXML public void deletar() throws IOException {
        // Metodo chamado pelo botao excluir no modal

        try {
            publicacao.excluirDivulgacao(); // exclui a publicacao enviada com uso de interface
            mensagemController.exibir("Sucesso", "Publicação Excluida", "accent"); // retorna para o usuario que deu certo
            modalPane.hide(); // fecha o modal
        } catch (Exception e) {
            //Retorna o resultado (erro) pelo mensagemController
            mensagemController.exibir("Erro ao Excluir", extrairMensagem(e), "danger");
            return; // A conta nao foi excluida: continua no modal
        }
    }

    private String extrairMensagem(Exception e) {
        // Transforma "Titulo: mensagem" (do java) em apenas "mensagem" para mostrar ao usuario

        String textoCompleto = e.getMessage();

        if (textoCompleto == null) {
            return "Erro desconhecido";
        }

        String[] partes = textoCompleto.split(": ");

        if (partes.length < 2) {
            return textoCompleto;
        }

        return partes[1];
    }
}