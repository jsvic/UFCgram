package com.example.ufcgram.controller;

import com.example.ufcgram.model.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.VBox;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Objects;

public class ControllerMainFeed {
    // controller da listagem dos posts recomendados

    @FXML private VBox mainFeed; // recupera o elemento pai do componente parcial
    @FXML private VBox postList; // recupera o elemento que lista os posts
    @FXML private Usuario usuarioSessao; // usuario em sessao
    @FXML private Feed feed; // feed do usuario em sessao

    private boolean status = true; // status se a tela esta aberta

    @FXML private ControllerModalDeletarPost modalExcluir; // modal de excluir post
    @FXML private ControllerModalEditarPost modalEditar; // modal de editar post
    @FXML private ControllerModalComentarios modalComentarios; // modal de comentarios do post
    @FXML private ControllerNavBar controllerNavBar; // modal do navBar
    @FXML private ControllerMensagem mensagemController; // controller da mensagem

    public void setControllerModals(ControllerModalDeletarPost controllerDeletar, ControllerModalEditarPost controllerEditar, ControllerModalComentarios controllerComentarios, ControllerNavBar controllerNavBar, ControllerMensagem controllerMensagem) {
        // recebe os controller necessarios
        modalExcluir = controllerDeletar;
        modalEditar = controllerEditar;
        modalComentarios = controllerComentarios;
        this.controllerNavBar = controllerNavBar;
        this.mensagemController = controllerMensagem;
    }

    public void setContaSessao(Usuario usuarioSessao) throws IOException {
        // recebe o usuario em sessao
        this.usuarioSessao = usuarioSessao;
        feed = new Feed(usuarioSessao); // cria a instancia de feed

        listarUsuarios(feed.recomendarPublicacoes()); // mostra os posts recomendados para o usuario
    }

    @FXML public void seguir(int matr) throws IOException {
        // segue o criador do post
        usuarioSessao.seguir(matr);
        listarUsuarios(feed.getPostsRecomendados()); // atualiza a lista dos posts recomendados
        controllerNavBar.listarUsuarios(feed.getUsuariosRecomendados()); // atualiza a lista de usuarios recomendados
    }

    @FXML public void deixarSeguir(int matr) throws IOException {
        // deixa de seguir o criador do post
        usuarioSessao.deixarSeguir(matr);
        listarUsuarios(feed.getPostsRecomendados()); // atualiza a lista dos posts recomendatod
        controllerNavBar.listarUsuarios(feed.getUsuariosRecomendados()); // atualiza a lista de usuarios recomendados
    }

    @FXML public void listarUsuarios(ArrayList<Publicacao> publicacoesList) throws IOException {
        String itemPublicacao;
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        postList.getChildren().clear(); // remove as publicacoes listadas
        for(Publicacao publicacao: publicacoesList) {

            if(Objects.equals(publicacao.getTipo(), "TEXTO")) {
                PublicacaoTexto texto = (PublicacaoTexto) publicacao; // caso seja um post do tipo texto, recupera o objeto do tipo texto
                itemPublicacao = """
                        <?import javafx.scene.layout.*?>
                        <?import javafx.scene.control.*?>
                        <?import atlantafx.base.controls.Card?>
                         <Card fx:id="%d" xmlns:fx="http://javafx.com/fxml/1" styleClass="postTexto">
                           <header>
                               <VBox styleClass="postHeader">
                                   <HBox styleClass="postHeaderInfos">
                                       <Label text="Criado por: %s" fx:id="criador" styleClass="title-3"/>
                                       <Region HBox.hgrow="ALWAYS" />
                                       <Label text="%s" styleClass="text-lighter"/>
                                       <MenuButton fx:id="configPost" managed="false" visible="false" text="⋮">
                                            <items>
                                             <MenuItem text="Editar" fx:id="editar"/>
                                             <MenuItem text="Excluir" fx:id="excluir"/>
                                            </items>
                                       </MenuButton>
                                   </HBox>
                                   <HBox>
                                       <Button text="Seguir" fx:id="btnSeguir" managed="false" visible="false" styleClass="accent"/>
                                       <Button text="Seguindo" fx:id="btnDeixarSeguir" managed="false" visible="false" styleClass="ordinary"/>
                                   </HBox>
                                   <Separator/>
                               </VBox>
                           </header>
                           <body>
                               <VBox>
                                   <TextArea text="%s"
                                             editable="false"
                                             wrapText="true"
                                             styleClass="postConteudo"/>
                               </VBox>
    
                           </body>
                           <footer>
                               <VBox>
                                   <Separator/>
                                   <Label text="%d curtidas  %d comentarios"  fx:id="qtdPost" styleClass="text-bold"/>
                                   <HBox fx:id="buttonGroup" styleClass="buttonGroup">
                                          <Button text="Curtir" fx:id="curtir" styleClass="accent"/>
                                          <Button text="Curtido" fx:id="removerCurtir" managed="false" visible="false" styleClass="ordinary"/>
                                          <Button text="Comentar" fx:id="comentar" styleClass="ordinary"/>
                                   </HBox>
                               </VBox>
                           </footer>
                        </Card>
                    """.formatted(texto.getIdPublicacao(),
                        feed.consultarUsuarioPorMatriucula(texto.getMatriculaCriador()).getNome(),
                        "%s - %s".formatted(texto.getDataHoraCriacao().format(formatoData), texto.getDataHoraCriacao().format(formatoHora)) ,texto.getTexto(), texto.totalCurtidas(),
                        texto.totalComentarios()); // cria o elemento do post, inserindo as informacoes do objeto
            } else {
                PublicacaoEvento evento = (PublicacaoEvento) publicacao;
                itemPublicacao = """
                        <?import javafx.scene.layout.*?>
                        <?import javafx.scene.control.*?>
                        <?import atlantafx.base.controls.Card?>
                         <Card fx:id="%d" xmlns:fx="http://javafx.com/fxml/1" styleClass="postEvento">
                              <header>
                                  <VBox styleClass="postHeader">
                                      <HBox>
                                          <Label text="%s" styleClass="title-3"/>
                                          <Region HBox.hgrow="ALWAYS" />
                                          <MenuButton fx:id="configPost" managed="false" visible="false" text="⋮">
                                          <items>
                                             <MenuItem text="Editar" fx:id="editar"/>
                                             <MenuItem text="Excluir" fx:id="excluir"/>
                                          </items>
                                          </MenuButton>
                                      </HBox>
                                      <HBox styleClass="postBtnSeguir">
                                          <Label text="Criado por: %s" fx:id="criador" styleClass="text-bold"/>
                                          <Button text="Seguir" fx:id="btnSeguir" managed="false" visible="false" styleClass="accent"/>
                                          <Button text="Seguindo" fx:id="btnDeixarSeguir" managed="false" visible="false" styleClass="ordinary"/>
                                          <Region HBox.hgrow="ALWAYS" />
                                          <Label text="%s" styleClass="text-lighter"/>
                                      </HBox>
                                      <Separator/>
                                  </VBox>
                              </header>
    
                              <body>
                                  <VBox>
                                      <TextArea text="%s"
                                                editable="false"
                                                wrapText="true"
                                                styleClass="postConteudo"/>
    
                                      <HBox styleClass="postEventoInfos">
                                          <Label text="Local: %s"/>
                                          <Region HBox.hgrow="ALWAYS" />
                                          <Label text="Data do Evento: %s"/>
                                      </HBox>
                                  </VBox>
    
                              </body>
                              <footer>
                                  <VBox>
                                      <Separator/>
                                      <Label text="%d curtidas  %d comentarios"  fx:id="qtdPost" styleClass="text-bold"/>
                                      <HBox fx:id="buttonGroup" styleClass="buttonGroup">
                                          <Button text="Curtir" fx:id="curtir" managed="false" visible="false" styleClass="accent"/>
                                          <Button text="Curtido" fx:id="removerCurtir" managed="false" visible="false" styleClass="ordinary"/>
                                          <Button text="Comentar" fx:id="comentar" styleClass="ordinary"/>
                                      </HBox>
                                  </VBox>
                              </footer>
                            </Card>
                    """.formatted(evento.getIdPublicacao(),  evento.getTitulo(),
                        feed.consultarUsuarioPorMatriucula(evento.getMatriculaCriador()).getNome(),
                        "%s - %s".formatted(evento.getDataHoraCriacao().format(formatoData), evento.getDataHoraCriacao().format(formatoHora)),
                        evento.getDescricao(), evento.getLocal(), evento.getDataEvento().toString(),
                        evento.totalCurtidas(), evento.totalComentarios()); // cria o elemento do post, inserindo as informacoes do objeto
            }
            FXMLLoader loader = new FXMLLoader(); // cria uma instancia do carregamento do fxml

            Parent item = loader.load(
                    new ByteArrayInputStream(
                            itemPublicacao.getBytes(StandardCharsets.UTF_8)
                    )
            ); // cria um elemento fxml a partir da string

            Button btnSeguir = (Button) loader.getNamespace().get("btnSeguir"); // pega o botao de seguir do elemento
            Button btnDeixarSeguir = (Button) loader.getNamespace().get("btnDeixarSeguir"); // pega o botao de deixar de seguir
            Button curtir = (Button) loader.getNamespace().get("curtir"); // pega o botao de curtir o post do elemento
            Button removerCurtir = (Button) loader.getNamespace().get("removerCurtir"); // pega o botao de remover curtida do elemento
            Button comentar = (Button) loader.getNamespace().get("comentar"); // pega o botao de comentar do elemento
            MenuButton configPost = (MenuButton) loader.getNamespace().get("configPost"); // pega o botao de configuracao do post
            MenuItem editar = (MenuItem) loader.getNamespace().get("editar"); // pega o botao de editar post
            MenuItem excluir = (MenuItem) loader.getNamespace().get("excluir"); // pega o botao de excluir post

            Usuario usuarioCriador = feed.consultarUsuarioPorMatriucula(publicacao.getMatriculaCriador()); // recupera o objeto do usuario criador do post

            if(usuarioCriador.getMatricula() == usuarioSessao.getMatricula()) {
                // caso o usuario em sessao seja o criador do post
                btnSeguir.setManaged(false); // faz os outros elementos desconsiderar o botao de seguir
                btnSeguir.setVisible(false); // faz o botao de seguir ser invisivel para o usuario
                btnDeixarSeguir.setManaged(false); // faz os outros elementos desconsiderar o botao de deixar de seguir
                btnDeixarSeguir.setVisible(false); // faz o botao de deixar de seguir ser invisivel para o usuario
                configPost.setManaged(true); // faz os outros elementos considerar do menu de configurar o post
                configPost.setVisible(true); // faz o menu de configuracao do post ser visivel para o usuario
            } else {
                configPost.setManaged(false); // faz os outros elementos desconsiderar do menu de configurar o post
                configPost.setVisible(false); // faz o menu de configuracao do post ser invisivel para o usuario
                if (usuarioSessao.consultarSeguindo(usuarioCriador)) {
                    // caso o usuario sessao esteja seguindo o criador do post
                    btnSeguir.setManaged(false); // faz os outros elementos desconsiderar o botao de seguir
                    btnSeguir.setVisible(false); // faz o botao de seguir ser invisivel para o usuario
                    btnDeixarSeguir.setManaged(true); // faz os outros elementos considerar o botao de deixar de seguir
                    btnDeixarSeguir.setVisible(true);  // faz o botao de deixar de seguir ser visivel para o usuario
                } else {
                    btnSeguir.setManaged(true); // faz os outros elementos considerar o botao de seguir
                    btnSeguir.setVisible(true); // faz o botao de seguir ser visivel para o usuario
                    btnDeixarSeguir.setManaged(false); // faz os outros elementos desconsiderar o botao de deixar de seguir
                    btnDeixarSeguir.setVisible(false); // faz o botao de deixar de seguir ser invisivel para o usuario
                }

            }

            if(publicacao.verificarCurtida(usuarioSessao)) {
                curtir.setManaged(false); // faz os outros elementos desconsiderar o botao de curit
                curtir.setVisible(false); // faz o botao de curtir ser invisivel para o usuario
                removerCurtir.setManaged(true); // faz os outros elementos considerar o botao de remover a curtida
                removerCurtir.setVisible(true); // faz o botao de tirar a curtida ser visivel para o usuario
            } else {
                curtir.setManaged(true); // faz os outros elementos considerar o botao de curit
                curtir.setVisible(true); // faz o botao de curtir ser visivel para o usuario
                removerCurtir.setManaged(false); // faz os outros elementos desconsiderar o botao de remover a curtida
                removerCurtir.setVisible(false); // faz o botao de tirar a curtida ser invisivel para o usuario
            }


            btnSeguir.setOnAction(event -> {
                try {
                    seguirCriador(publicacao.getMatriculaCriador());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }); // adiciona o evento no botao de seguir o criador do post
            btnDeixarSeguir.setOnAction(event -> {
                try {
                    deixarSeguircriador(publicacao.getMatriculaCriador());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }); // adiciona o evento no botao de deixar de seguir o criador do post
            editar.setOnAction(event -> abrirModalEditar(publicacao)); // adiciona evento no botao de edtiar post
            excluir.setOnAction(event -> abrirModalExcluir(publicacao)); // adiciona evento no boatao de excluir post
            curtir.setOnAction(event -> curtir(event, publicacao)); // adicioan evento no botao de curtir post
            removerCurtir.setOnAction(event -> removerCurtir(event, publicacao)); // adiciona evento de remover a curtida do post
            comentar.setOnAction(event -> {
                try {
                    abrirModalComentarios(publicacao);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }); // adiciona evento no botao de comentar o post
            postList.getChildren().add(item); // adiciona o elemento no elemento de listar posts recomendados
        }
    }

    @FXML
    private void seguirCriador(int matr) throws IOException {
        // segue o criador do post
        seguir(matr);
    }

    @FXML
    private void deixarSeguircriador(int matr) throws IOException {
        // deixa de seguir o criador do post
        deixarSeguir(matr);
    }

    @FXML
    public void curtir(ActionEvent event, Publicacao publicacao) {
        // curte a publicacao

        new Curtida(usuarioSessao.getMatricula()).curtirPublicacao(publicacao);

        Node elemento = (Node) event.getSource(); // recupera o elemento clicado
        Button curtir = (Button) elemento.getParent().lookup("#curtir"); // recupera o botao de curtir do elemento
        Button removerCurtir = (Button) elemento.getParent().lookup("#removerCurtir"); // recupera o botao de remover curtida do elemento

        curtir.setManaged(false); // faz os outros elementos desconsiderar o botao de curit
        curtir.setVisible(false); // faz o botao de curtir ser invisivel para o usuario
        removerCurtir.setManaged(true); // faz os outros elementos considerar o botao de remover a curtida
        removerCurtir.setVisible(true); // faz o botao de tirar a curtida ser visivel para o usuario
    }

    @FXML
    public void removerCurtir(ActionEvent event, Publicacao publicacao) {
        // remove a curtida do post
        new Curtida(usuarioSessao.getMatricula()).removerCurtida(publicacao);

        Node elemento = (Node) event.getSource(); // recupera o elemento clicado
        Button curtir = (Button) elemento.getParent().lookup("#curtir"); // recupera o botao de curtir do elemento
        Button removerCurtir = (Button) elemento.getParent().lookup("#removerCurtir"); // recupera o botao de remover curtida do elemento

        curtir.setManaged(true); // faz os outros elementos considerar o botao de curit
        curtir.setVisible(true); // faz o botao de curtir ser visivel para o usuario
        removerCurtir.setManaged(false); // faz os outros elementos desconsiderar o botao de remover a curtida
        removerCurtir.setVisible(false); // faz o botao de tirar a curtida ser invisivel para o usuario
    }

    @FXML public void abrirModalExcluir(Publicacao publicacao) {
        // abre o modal para excluir o post
        modalExcluir.abrirModal(); // chama o controller do modal para abrir
        modalExcluir.setPublicacao(publicacao); // passa a publicacao para o modal
        modalExcluir.setControllers(mensagemController); // passa o controller do componente de mensagem para o modal
    }
    @FXML public void abrirModalEditar(Publicacao publicacao) {
        // abre o modal para editar o post
        modalEditar.abrirModal(); // chama o controller do modal para abrir
        modalEditar.setPublicacao(publicacao); // passa a publicacao para o modal
        modalEditar.setControllers(mensagemController); // passa o controller do componente de mensagem para o modal
    }

    @FXML
    public void abrirModalComentarios(Publicacao publicacao) throws IOException {
        // abre o modal dos comentarios do post
        modalComentarios.abrirModal(publicacao, usuarioSessao); // chama o controller  do modal e passa a publicacao e o usuario em sessao
        modalComentarios.setControllers(mensagemController);
    }

    @FXML public void alterarStatus() {
        status = !status;

        mainFeed.setManaged(status);
        mainFeed.setVisible(status);
    }

    @FXML public void fechar() {
        // fecha a tela de listagem dos posts recomendados
        status = false;

        mainFeed.setManaged(status);
        mainFeed.setVisible(status);
    }

    @FXML public void abrir() {
        // abre a tela de listagem dos posts recomendados
        status = true;

        mainFeed.setManaged(status);
        mainFeed.setVisible(status);
    }

    public boolean getStatus() {
        return status;
    }
}

