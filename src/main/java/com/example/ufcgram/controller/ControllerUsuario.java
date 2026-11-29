package com.example.ufcgram.controller;

import atlantafx.base.controls.Card;
import com.example.ufcgram.model.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Serial;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;

public class ControllerUsuario {
    // controller para a tela de perfil

    @FXML private Label nomeConta; // recupera o elemento do nome da conta
    @FXML private Label cursoConta; // recupera o elemento do curso da conta
    @FXML private Label seguidores; // recupera o elemento dos seguidores da conta
    @FXML private Label seguindos; // recupera o elemento dos seguindos da conta
    @FXML private Label seguidoresComuns; // recupera o elemento dos seguindos da conta
    @FXML private TextArea descricaoConta; // recupera o elemento da descricao da conta
    @FXML private Label emailConta; // recupera o elemento do email da conta
    @FXML private Label idadeConta; // recupera o elemento da idade da conta
    @FXML private Label generoConta; // recupera o elemento do genero da conta
    @FXML private Label matrConta; // recupera o elemento da matricula da conta
    @FXML private Label campusConta; // recupera o elemento do campus da conta
    @FXML private Label semetreConta; // recupera o elemento do semestre da conta

    @FXML private VBox postList; // recupera o elemento para listar os posts da conta
    @FXML private HBox usuario; // recupera o elemento pai do elemento parcial
    @FXML private Button btnSeguir; // recupera o elemento do botao de seguir a conta
    @FXML private Button btnDeixarSeguir; // recupera o elemento do botao de deixar de seguir a conta
    @FXML private Button listPostCriados; // recupera o elemento para listar os posts que a conta criou
    @FXML private Button listPostCurtidos; // recupera o elemento para lsitar os posts que a conta em sessao curtiu
    @FXML private Button listPostsComentados; // recupera o elemento para listar os posts que a conta em sessao comentou

    private boolean status = false; // status para a tela esta aberta ou nao
    private String listPost; // define qual a lista de post esta vigente

    @FXML TextField inPesquisa; // campo de busca do post

    private Usuario usuarioSessao; // usuario em sessao
    private Usuario usuarioPerfil; // usuario do perfil
    private Feed feed; // feed  do usuario em sessao

    @FXML ControllerModalDeletarPost modalExcluir; // controller do modal de deletar o post
    @FXML ControllerModalEditarPost modalEditar; // controller do modal de editar o post
    @FXML ControllerModalComentarios modalComentarios; // controller do modal de comentarios do post
    @FXML ControllerNavBar controllerNavBar; // controller do modal do navbar
    @FXML private ControllerMensagem mensagemController; // controller do modal da mensagem

    public void setControllerModals(ControllerModalDeletarPost controllerDeletar, ControllerModalEditarPost controllerEditar, ControllerModalComentarios controllerComentarios, ControllerNavBar controllerNavBar, ControllerMensagem controllerMensagem) {
        // recebe os controller necessarios
        modalExcluir = controllerDeletar;
        modalEditar = controllerEditar;
        modalComentarios = controllerComentarios;
        this.controllerNavBar = controllerNavBar;
        this.mensagemController = controllerMensagem;
    }

    public void setContas(Usuario usuarioSessao, Usuario usuarioPerfil) throws IOException {
        // recebe as contas em sessao e a do perfil
        this.usuarioSessao = usuarioSessao;
        this.usuarioPerfil = usuarioPerfil;
        feed = new Feed(usuarioSessao);

        mostarInfos(); // exibe as informacoes do perfil
        listarPublicacoes(usuarioPerfil.recuperarPublicacoes()); // lista as publicacoes criadas do perfil
    }

    @FXML public void seguir(int matr) throws IOException {
        // seguir o perfil
        usuarioSessao.seguir(matr);
        listarPublicacoes(usuarioPerfil.recuperarPublicacoes()); // atualiza a listagem de publicoes criadas
        controllerNavBar.listarUsuarios(feed.getUsuariosRecomendados()); // atualiza a listagem de usuarios recomendados
        mostarInfos(); // atualiza as informacoes da tela de perfil
        btnSeguir.setManaged(false); // faz os outros elementos desconsiderar o botao de seguir
        btnSeguir.setVisible(false); // faz o botao de seguir ser invisivel para o usuario
        btnDeixarSeguir.setManaged(true); // faz os outros elementos considerar o botao de deixar de seguir
        btnDeixarSeguir.setVisible(true); // faz o botao de deixar de seguir ser visivel para o usuario
    }

    @FXML public void deixarSeguir(int matr) throws IOException {
        // deixar de seguir o perfil
        usuarioSessao.deixarSeguir(matr);
        listarPublicacoes(usuarioPerfil.recuperarPublicacoes()); // atualiza a listagem de publicoes criadas
        controllerNavBar.listarUsuarios(feed.getUsuariosRecomendados()); // atualiza a listagem de usuarios recomendados
        mostarInfos(); // atualiza as informacoes da tela de perfil
        btnSeguir.setManaged(true); // faz os outros elementos considerar o botao de seguir
        btnSeguir.setVisible(true); // faz o botao de seguir ser visivel para o usuario
        btnDeixarSeguir.setManaged(false); // faz os outros elementos desconsiderar o botao de deixar de seguir
        btnDeixarSeguir.setVisible(false); // faz o botao de deixar de seguir ser invisivel para o usuario
    }

    @FXML public void listarPublicacoes(ArrayList<Publicacao> publicacoesList) throws IOException {
        // listar as publicacoes do usuario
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
        // curte o post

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
    }


    @FXML public void alterarStatus() {
        status = !status;

        usuario.setManaged(status);
        usuario.setVisible(status);
    }

    @FXML public void abrir() {
        // abre a tela de perfil
        status = true;

        usuario.setManaged(status);
        usuario.setVisible(status);
    }

    @FXML public void fechar() {
        // fecha a tela de perfil
        status = false;

        usuario.setManaged(status);
        usuario.setVisible(status);
    }

    @FXML public void seguirPerfil() throws IOException {
        // segue o perfil
        seguir(usuarioPerfil.getMatricula());
    }

    @FXML public void deixarSeguirPerfil() throws IOException {
        // deixa de seguir o perfil
        deixarSeguir(usuarioPerfil.getMatricula());

    }

    @FXML
    public void listarCurtidos() throws IOException {
        // lista os posts curtidos do usuario em sessao
        listPost = "CURTIDOS";
        listarPublicacoes(usuarioSessao.recuperarPublicacoesCurtidas());
    }

    @FXML
    public void listarComentadas() throws IOException {
        // lista os posts comentados do usuario em sessao
        listPost = "COMENTADOS";
        listarPublicacoes(usuarioSessao.recuperarPublicacoesComentadas());
    }

    @FXML
    public void listarCriados() throws IOException {
        // lista os posts criados do usuario em sessao
        listPost = "CRIADOS";
        listarPublicacoes(usuarioSessao.recuperarPublicacoes());
    }

    public ArrayList<Publicacao>  buscar(ArrayList<Publicacao> publicacoes, String busca) {
        // busca as publicacoes com base, caso seja do tipo texto, pelo conteudo, e caso seja do tipo evento, pelo titulo

        ArrayList<Publicacao> publicacoesBuscadas = new ArrayList<>();
        PublicacaoEvento evento;
        PublicacaoTexto texto;
        for(Publicacao publicacao : publicacoes) {
            if(Objects.equals(publicacao.getTipo(), "TEXTO")) {
                texto = (PublicacaoTexto) publicacao;

                if(texto.getTexto().toLowerCase().startsWith(busca.toLowerCase())) {
                    publicacoesBuscadas.add(publicacao);
                }
            } else {
                evento = (PublicacaoEvento) publicacao;

                if(evento.getTitulo().toLowerCase().startsWith(busca.toLowerCase())) {
                    publicacoesBuscadas.add(publicacao);
                }
            }
        }

        return publicacoesBuscadas;
    }

    @FXML
    public void buscarPublicacoes() throws IOException {
        // define em qual lista de publicacoes vai ocorrer a busca
        ArrayList<Publicacao> publicacoes = new ArrayList<>();
        if(usuarioSessao.getMatricula() == usuarioPerfil.getMatricula()) {
            // caso seja o perfil da conta em sessao
            if (Objects.equals(listPost, "CRIADOS")) {
                // caso esteja listado os posts criados
                publicacoes = usuarioSessao.recuperarPublicacoes();
            } else if (Objects.equals(listPost, "COMENTADOS")) {
                // caso esteja listado os posts comentados
                publicacoes = usuarioSessao.recuperarPublicacoesComentadas();
            } else {
                // caso esteja listado os posts curtidos
                publicacoes = usuarioSessao.recuperarPublicacoesCurtidas();
            }
        } else {
            // caso seja o perfil de outros usuario
            System.out.printf("\nNome do Perfil: %s\n", usuarioPerfil.getNome());
            publicacoes = usuarioPerfil.recuperarPublicacoes(); // busca pelos posts criados pelo usuario
        }

        listarPublicacoes(buscar(publicacoes, inPesquisa.getText())); // lista os posts buscados
    }



    private void mostarInfos() {
        // mostra as informacoes do perfil
        usuarioPerfil.atualizarDados(); // atualiza o numero de seguidores e seguindo

        nomeConta.setText(usuarioPerfil.getNome());
        cursoConta.setText(usuarioPerfil.getCurso());
        seguidores.setText(String.format("Seguidores: %d", usuarioPerfil.getSeguidores().size()));
        seguindos.setText(String.format("Seguindos: %d", usuarioPerfil.getSeguindos().size()));
        descricaoConta.setText(usuarioPerfil.getBio());
        emailConta.setText(usuarioPerfil.getEmail());
        idadeConta.setText(String.valueOf(usuarioPerfil.getIdade()));
        generoConta.setText(String.valueOf(usuarioPerfil.getGenero()));
        matrConta.setText(String.valueOf(usuarioPerfil.getMatricula()));
        campusConta.setText(usuarioPerfil.getCampus());
        semetreConta.setText(usuarioPerfil.getSemestreInicial());

        if(usuarioSessao.getMatricula() == usuarioPerfil.getMatricula()) {
            // caso seja a tela de perfil do usuario em sessao

            btnSeguir.setVisible(false);
            btnSeguir.setManaged(false);
            btnDeixarSeguir.setVisible(false);
            btnDeixarSeguir.setManaged(false);
            listPostCriados.setManaged(true);
            listPostCriados.setVisible(true);
            listPostCurtidos.setManaged(true);
            listPostCurtidos.setVisible(true);
            listPostsComentados.setManaged(true);
            listPostsComentados.setVisible(true);
        } else {

            if(!usuarioSessao.seguidoresComuns(usuarioPerfil.getMatricula()).isEmpty()) {
                int qtd = 0;
                String textoComuns = "Usuários que seguem esse perfil: ";
                for(Usuario usuario : usuarioSessao.seguidoresComuns(usuarioPerfil.getMatricula())) {
                    System.out.printf("\n%s\n", textoComuns);
                    if(qtd == 0) {
                        textoComuns +=  "%s".formatted(usuario.getNome());
                    } else {
                        textoComuns +=  ", %s".formatted(usuario.getNome());
                    }
                    qtd++;
                    if(qtd == 3) {
                        textoComuns += " e outros %d usuarios".formatted(usuarioSessao.seguidoresComuns(usuarioPerfil.getMatricula()).size() - 3);
                        break;
                    }
                }

                seguidoresComuns.setText(textoComuns);
            }

            listPostCriados.setManaged(false);
            listPostCriados.setVisible(false);
            listPostCurtidos.setManaged(false);
            listPostCurtidos.setVisible(false);
            listPostsComentados.setManaged(false);
            listPostsComentados.setVisible(false);

            if(usuarioSessao.consultarSeguindo(usuarioPerfil)) {
                btnDeixarSeguir.setVisible(true);
                btnDeixarSeguir.setManaged(true);
                btnSeguir.setVisible(false);
                btnSeguir.setManaged(false);
            } else {
                btnDeixarSeguir.setVisible(false);
                btnDeixarSeguir.setManaged(false);
                btnSeguir.setVisible(true);
                btnSeguir.setManaged(true);
            }
        }
    }

    public boolean getStatus() {
        // retorna se a tela esta aberta ou nao
        return status;
    }
}
