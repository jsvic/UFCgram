package com.example.ufcgram.controller;

import atlantafx.base.controls.ModalPane;
import atlantafx.base.layout.ModalBox;
import com.example.ufcgram.model.Publicacao;
import com.example.ufcgram.model.PublicacaoEvento;
import com.example.ufcgram.model.PublicacaoTexto;
import com.example.ufcgram.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Objects;

public class ControllerModalEditarPost {

    @FXML
    private ModalPane modalPane; // Referencia o fundo do modal
    @FXML private ModalBox modalBox; // Referencia o conteudo do modal

    @FXML private VBox formEvento; // recupera o form para post evento
    @FXML private VBox formTexto; // recupera o form para post texto

    @FXML
    TextArea inTexto; // recupera o campo texto, para post texto
    @FXML
    TextField inTitulo; // recupera o campo titulo
    @FXML TextField inLocal; // recupera o campo local
    @FXML DatePicker inData; // recupera o campo data
    @FXML TextArea inDescricao; // recupera o campo descricao

    //Controller do componente Mensagem
    @FXML private ControllerMensagem mensagemController;

    private Publicacao publicacao; // publicacao a ser editada

    @FXML public void initialize() {
        // Metodo que executa assim que o FXMl é iniciado

        modalBox.setOnClose((e) -> modalPane.hide()); // quando o usuario clicar no "x", fecha o modal
    }

    public void setControllers(ControllerMensagem mensagemController) {
        // recupera o controller da mensagem
        this.mensagemController = mensagemController;
    }

    public void setPublicacao(Publicacao publicacao) {
        // recebe a publicacao
        this.publicacao = publicacao;
        mostrarInfo(); // mostra as informacoes nos campos
        if(Objects.equals(publicacao.getTipo(), "TEXTO")) {
            mostrarFormTexto(); // mostra o form para publicacao texto
        } else {
            mostrarFormEvento(); // mostra o form para publicacao evento
        }
    }

    @FXML public void abrirModal() {
        // Metodo chamado pelo botao excluir conta

        modalPane.show(modalBox);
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

    @FXML public void mostrarFormTexto() {
        // esconde o form tipo evento e mostra o form texto
        formEvento.setManaged(false);
        formEvento.setVisible(false);
        formTexto.setManaged(true);
        formTexto.setVisible(true);
    }

    @FXML public void mostrarFormEvento() {
        // esconde o form tipo texto e mostra o from evento
        formTexto.setManaged(false);
        formTexto.setVisible(false);
        formEvento.setManaged(true);
        formEvento.setVisible(true);
    }

    @FXML public void editar() throws IOException {
        // edita o post
        if(Objects.equals(publicacao.getTipo(), "TEXTO")) {
            editarTexto(); // caso o post seja do tipo texto
        } else {
            editarEvento(); // caso o post seja do tipo evento
        }

        modalPane.hide(); // fecha a janela apos a atualizacao
    }

    @FXML public void editarEvento() {
        // atualiza o post tipo evento

        String titulo, local, descricao;
        LocalDate data;

        titulo = inTitulo.getText();
        local = inLocal.getText();
        descricao = inDescricao.getText();
        data = inData.getValue();

        try {
            // cria o objeto publicacao evento com as informacoes dos campos
            PublicacaoEvento evento = (PublicacaoEvento) publicacao;
            evento.setTitulo(titulo);
            evento.setLocal(local);
            evento.setDescricao(descricao);
            evento.setDataEvento(data);

            publicacao.editarDivulgacao(); // realiza a edicao usando interface
            mensagemController.exibir("Editado", "Publicação Evento Editado", "accent"); // retorna para o usuario que foi editado
        } catch (Exception e) {
            mensagemController.exibir("Erro", extrairMensagem(e), "danger"); // retorna a excessao pro usuario
        }

    }

    @FXML public void editarTexto() {
        // atualiza o post tipo texto

        try {
            // cria o objeto publicacao texto com as informacoes dos campos
            PublicacaoTexto texto = (PublicacaoTexto) publicacao;
            texto.setTexto(inTexto.getText());
            texto.editarDivulgacao(); // realiza a edicao usando interface
            mensagemController.exibir("Editado", "Publicação Texto Editado", "accent"); // retorna para o usuario que foi editado
        } catch (Exception e) {
            mensagemController.exibir("Erro", extrairMensagem(e), "danger"); // retorna a excessao pro usuario
        }
    }

    @FXML public void mostrarInfo() {
        // mostra as informacoes do post no campo
        if(Objects.equals(publicacao.getTipo(), "TEXTO")) {
            // caso seja do tipo texto
            PublicacaoTexto texto = (PublicacaoTexto) publicacao;
            inTexto.setText(texto.getTexto());
        } else {
            // caso seja do tipo evento
            PublicacaoEvento evento = (PublicacaoEvento)  publicacao;
            inTitulo.setText(evento.getTitulo());
            inLocal.setText(evento.getLocal());
            inData.setValue(evento.getDataEvento());
            inDescricao.setText(evento.getDescricao());
        }
    }
}