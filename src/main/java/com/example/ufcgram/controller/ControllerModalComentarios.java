package com.example.ufcgram.controller;

import atlantafx.base.controls.ModalPane;
import atlantafx.base.layout.ModalBox;
import com.example.ufcgram.model.Comentario;
import com.example.ufcgram.model.Feed;
import com.example.ufcgram.model.Publicacao;
import com.example.ufcgram.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ControllerModalComentarios {

    @FXML private TextArea inComentario;

    @FXML
    private ModalPane modalPane; // Referencia o fundo do modal
    @FXML private ModalBox modalBox; // Referencia o conteudo do modal
    @FXML private VBox comentariosList; // referencia o elemento de listagem dos posts

    //Controller do componente Mensagem
    @FXML private ControllerMensagem mensagemController; // controller do elemento da mensagem

    private Usuario usuarioSessao; // usuario em sessao
    private Publicacao publicacao; // publicacao a ser listada os comentarios

    @FXML public void initialize() {
        // Metodo que executa assim que o FXMl é iniciado

        modalBox.setOnClose((e) -> modalPane.hide()); // define o evento de fechar ao clicar no "x"
    }

    @FXML public void abrirModal(Publicacao publicacao, Usuario usuarioSessao) throws IOException {
        // Metodo chamado pelo botao excluir conta

        this.publicacao = publicacao;
        this.usuarioSessao = usuarioSessao;
        listarComentario(publicacao.getComentarios());
        modalPane.show(modalBox);
    }

    @FXML
    public void listarComentario(ArrayList<Comentario> comentarios) throws IOException {
        // lista os comentarios do post
        String itemComentario;
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");

        comentariosList.getChildren().clear(); // exclue os posts listados
        for(Comentario comentario: comentarios) {
            itemComentario = """
                      <?import javafx.scene.control.*?>
                      <?import javafx.scene.layout.*?>
                      <?import atlantafx.base.controls.ModalPane?>
                      <?import atlantafx.base.layout.ModalBox?>
                      <?import atlantafx.base.controls.Card?>
                      
                        <VBox xmlns="http://javafx.com/javafx" xmlns:fx="http://javafx.com/fxml" fx:id="%d" styleClass="contentComentario">
                            <HBox styleClass= "comentarioHeader">
                               <Label text="%s" styleClass="text-bold"/>
                               <Region HBox.hgrow="ALWAYS" />
                               <Label text="%s" styleClass="text-bold"/>
                               <MenuButton fx:id="configComentario" managed="false" visible="false" text="⋮">
                                          <items>
                                             <MenuItem text="Editar" fx:id="editar"/>
                                             <MenuItem text="Excluir" fx:id="excluir"/>
                                          </items>
                               </MenuButton>
                            </HBox>
                        <HBox styleClass="editPost">
                           <TextArea text="%s"
                                     editable="false"
                                     wrapText="true"
                                     fx:id="textComentario"
                                     styleClass="textPost"/>
                           <VBox styleClass="buttonGroup">
                                <Button text="Editar" fx:id="btnEditar" managed="false" visible="false" styleClass="accent"/>
                                <Button text="Cancelar" fx:id="btnCancelar" managed="false" visible="false" styleClass="danger"/>
                          </VBox>
                       </HBox>
                        </VBox>
                    """.formatted(comentario.getIdComentario(),
                    new Feed().consultarUsuarioPorMatriucula(comentario.getMatriculaUsuario()).getNome(),
                    "%s - %s".formatted(comentario.getDataHoraInteracao().format(formatoData), comentario.getDataHoraInteracao().format(formatoHora)), comentario.getTexto()); // cria o elemento do comentario inserindo as informacoes do objeto
            FXMLLoader loader = new FXMLLoader(); // instancia um objeto de carregamento do FXML

            Parent item = loader.load(
                    new ByteArrayInputStream(itemComentario.getBytes(StandardCharsets.UTF_8))
            ); // cria um elemento FXML a partir de uma String


            MenuButton configComentario = (MenuButton) loader.getNamespace().get("configComentario"); // pega o menu de configuracao do comentario
            Button btnEditar = (Button) loader.getNamespace().get("btnEditar"); // pega o botao de habilitar a edicao comentario
            Button btnCancelar = (Button) loader.getNamespace().get("btnCancelar"); // pega o botao de cancelar a edicao do comentario
            MenuItem editar = (MenuItem) loader.getNamespace().get("editar"); // pega o botao de edicao do comentario
            MenuItem excluir = (MenuItem) loader.getNamespace().get("excluir"); // pega o botao de excluir o comentario
            TextArea textComentario = (TextArea) loader.getNamespace().get("textComentario"); // pega o campo do conteudo do comentario

            if(usuarioSessao.getMatricula() == comentario.getMatriculaUsuario()) {
                // caso o comentario seja feito pelo usuario em sessao, mostra as configuracoes do comentario
                configComentario.setVisible(true);
                configComentario.setManaged(true);
            }

            editar.setOnAction(event -> habilitarEdicao(textComentario, btnEditar, btnCancelar)); // define um evento ao clicar no botao de habilitar a edicao
            excluir.setOnAction(event -> {
                try {
                    excluirComentario(comentario);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }); // define o evento ao clicar o botao de excluir

            btnEditar.setOnAction(event -> {
                try {
                    editarComentario(textComentario, comentario, btnEditar, btnCancelar);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }); // define um evento ao clicar no botao de editar o comentario
            btnCancelar.setOnAction(event -> desabilitarEdicao(comentario, textComentario, btnEditar, btnCancelar)); // define um evento ao clicar no botao de cancelar a edicao
            comentariosList.getChildren().add(item); // adiciona o elemento do comentario na listagem de comentagens
        }
    }

    @FXML
    public void comentar() throws IOException {
        // cria um comentario
        Comentario comentario = new Comentario(usuarioSessao.getMatricula(), inComentario.getText(), publicacao); // cria um objeto comentario com as informacoes da conta em sessao e do campo do comentario

        try {
            comentario.divulgar(); // cria um novo comentario através da interface divulgar
            listarComentario(publicacao.getComentarios()); // lista os comentarios novamente
            mensagemController.exibir(
                    "Comentário Feito",
                    "Comentário feito na publicação",
                    "accent"
            );
        } catch (Exception e) {
            mensagemController.exibir(
                    "Erro ao comentar",
                    extrairMensagem(e),
                    "danger"
            );
        }
        limpar(); // limpa o campo do conteudo do comentario
    }

    @FXML
    public void habilitarEdicao(TextArea textComentario, Button editar, Button cancelar) {
        // habilita editar o conteudo do comentario
        textComentario.setEditable(true); // permite editar o conteudo do comentario
        textComentario.setStyle("-fx-background-color:-color-bg-default;"); // altera a cor de fundo
        editar.setVisible(true);
        editar.setManaged(true);
        cancelar.setVisible(true);
        cancelar.setManaged(true);
    }

    @FXML
    public void desabilitarEdicao(Comentario comentario, TextArea textComentario, Button editar, Button cancelar) {
        // desabilita editar o comentario
        textComentario.setEditable(false); // impossibilita a edicao do conteudo do comentario
        textComentario.setStyle("-fx-background-color:-color-bg-subtle;"); // volta com a cor de fundo normal
        textComentario.setText(comentario.getTexto()); // volta com o valor original do comentario
        editar.setManaged(false);
        editar.setVisible(false);
        cancelar.setManaged(false);
        cancelar.setVisible(false);
    }

    @FXML
    public void editarComentario(TextArea textComentario, Comentario comentario, Button editar, Button cancelar) throws IOException {
        // altera o valor do conteudo do comentario
        String comentarioOriginal = comentario.getTexto();
        comentario.setTexto(textComentario.getText()); // muda o valor do texto do comentario pelo valor do campo inserido pelo usuario
        comentario.setPublicacao(publicacao); //o comentario vem sem publicacao do banco de dados, para isso o set

        try {
            comentario.editarDivulgacao(); //edita comentario com interface
            desabilitarEdicao(comentario, textComentario, editar, cancelar); // desabilita a edicao
            mensagemController.exibir(
                    "Edição do Comentário",
                    "Comentário editado",
                    "accent"
            );
        } catch (Exception e) {
            comentario.setTexto(comentarioOriginal);
            mensagemController.exibir(
                    "Erro ao editar comentário",
                    extrairMensagem(e),
                    "danger"
            );
        }

        listarComentario(publicacao.getComentarios()); // lista os comentarios novamente
    }

    @FXML
    public void excluirComentario(Comentario comentario) throws IOException {
        // remove um comentario
        comentario.setPublicacao(publicacao);
        try {
            comentario.excluirDivulgacao();
            listarComentario(publicacao.getComentarios()); // lista os comentarios ja com o comentario excluido
            mensagemController.exibir(
                    "Comentário excluido",
                    "Comentário foi deletado com sucesso",
                    "accent"
            );
        } catch (Exception e) {
            mensagemController.exibir(
                    "Erro ao deletar comentário",
                    extrairMensagem(e),
                    "danger"
            );
        }
    }

    @FXML
    public void limpar() {
        // limpa o campo de criar comentario
        inComentario.setText("");
    }

    public void setControllers(ControllerMensagem controllerMensagem) {
        this.mensagemController = controllerMensagem;
    }

    //Metodo de extração de mensagem (obs.: eu copiei e colei em CadastroFinais)
    private String extrairMensagem(Exception e) {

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