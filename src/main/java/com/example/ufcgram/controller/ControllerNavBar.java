package com.example.ufcgram.controller;


import com.example.ufcgram.model.Feed;
import com.example.ufcgram.model.Usuario;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class ControllerNavBar {
    // Controller para o elemento navbar da tela do feed

    @FXML private ControllerMainFeed mainFeedController; // controller da listagem dos posts recomendados
    @FXML private ControllerUsuario usuarioController; // controller da tela do perfil
    @FXML private ControllerCriarPublicacao createPostController; // controller da criacao do post

    @FXML private Button navButton; // recupera o botao de abrir tela de perfil/listagem dos posts recomendados
    @FXML private VBox usuarioList; // recupera o componente dos usuarios recomendados
    @FXML private Button btnCriarPublicacao; // recupera o botao para abrir a tela de criar publicacao

    private Usuario usuarioSessao; // usuario em sessao
    private Usuario usuarioPefil; // caso o usuario clique em algum usuario recomendado, recupera o objeto
    private Feed feed; // objeto do feed

    @FXML TextField inNome; // recupera o campo de buscar usuario

    @FXML public void setContaSessao(Usuario usuarioSessao) throws IOException {
        // recebe a conta em sessao

        this.usuarioSessao = usuarioSessao;
        feed = new Feed(usuarioSessao); // cria o objeto feed
        listarUsuarios(feed.getUsuariosRecomendados()); // lista os usuarios recomendados para o usuario em sessao
    }

    @FXML public void setMainFeedController(ControllerMainFeed controller) {
        // recebe o controller do componente de listagem dos posts recomendados
        mainFeedController = controller;
    }

    @FXML public void setContaController(ControllerUsuario controlller) {
        // recebe o controller do componentes da tela perfil
        usuarioController = controlller;
    }

    @FXML public void setCreatePostController(ControllerCriarPublicacao controlller) {
        // recebe o controller de criar post
        createPostController = controlller;
    }

    @FXML
    public void abrirFeed() {
        // abre a tela de listagem dos posts recomendados
        navButton.setText("Feed"); // muda o valor do texto do botao de abrir a tela perfil / listagem de posts recomendados
        btnCriarPublicacao.setText("Criar Publicação"); // muda o texto do botao de abrir a tela de criar post
        usuarioController.fechar(); // caso a tela de perfil esteja aberto, fecha a tela
        createPostController.fechar(); // caso a tela de criar post esteja aberto, fecha a tela
        mainFeedController.abrir(); // abre a tela de listagem de post recomendados esteja aberto
    }

    public void abrirConta() throws IOException {
        // abre a tela de tela de perfil
        navButton.setText("Feed"); // altera o texto do bottao de abrir a tela perfil / listagem de posts recomendados
        btnCriarPublicacao.setText("Criar Publicação"); // muda o valor do texto que abre a tela de criar post
        mainFeedController.fechar(); // caso a tela de listagem de post recomendados esteja aberto, fecha a tela
        createPostController.fechar(); // caso a tela de criar post esteja aberto, fecha a tela
        usuarioController.abrir(); // abre a tela de perfil do usuario recomendado
        usuarioController.setContas(usuarioSessao, usuarioPefil); // insere a conta em sessao e a conta recomendada
    }

    @FXML
    public void abrirContaSessao() throws IOException {
        // abre a tela do pefil do usuario em sessao
        usuarioPefil = usuarioSessao; // insere a conta em sessao como conta da tela de perfil

        if(usuarioController.getStatus()) {
            // Se a tela de perfil esteja aberta
            navButton.setText("Ver Conta"); // muda o valor do botao de abrir a tela de perfil
            mainFeedController.abrir(); // abre o componente de listagem de post recomendado
            usuarioController.fechar(); // fecha a tela de perfil
        } else {
            // Se tiver Fechado
            abrirConta(); // abre a tela de perfil
        }
    }

    @FXML
    public void abrirContaPerfil(MouseEvent event) throws IOException {
        // chamado ao clicar em algum usuario recomendado
          Node elemento = (Node) event.getSource(); // recupera o elemento clicado

        int id = Integer.parseInt(elemento.getId()); // recupera o fx:id (matricula da conta) do elemento

        usuarioPefil = feed.consultarUsuarioPorMatriucula(id); // retorna o objeto a partir da matricula e passa para o objeto do usuario da tela de perfil

        abrirConta(); // abre a tela de perfil
    }

    @FXML
    public void abrirCriarPublicacao() {
        // abre a tela de criar post
        if(createPostController.getStatus()) {
            // se tiver Aberto
            btnCriarPublicacao.setText("Criar Publicação"); // Altera o valor do texto do botao de abrir tela de perfil
            mainFeedController.abrir(); // abre a listagem dos posts recomendados
            createPostController.fechar(); // fecha a tela de criar post
        } else {
            // se tiver Fechado
            btnCriarPublicacao.setText("Feed"); // muda o texto do botao de criar publicacao
            navButton.setText("Ver Conta"); // muda o texto do botao de abrir tela de perfil
            mainFeedController.fechar(); // fecha a listagem dos posts recomendados
            usuarioController.fechar(); // fecha a tela do usuario
            createPostController.abrir(); // abre a tela de criar post
            createPostController.setUsuarioSessao(usuarioSessao); // insere o usuario em sessao na tela de criar post
            createPostController.setControllerNavbar(this); // insere o controller para o controller da tela de criar post
        }
    }

    @FXML public void listarUsuarios(ArrayList<Usuario> usuariosList) throws IOException {
        // lista os usuarios recomendados
        String itemUsuario;
        usuarioList.getChildren().clear(); // limpa todos os usuarios
        for(Usuario usuario: usuariosList) {
            itemUsuario = """
                        <?import javafx.scene.layout.HBox?>
                        <?import javafx.scene.layout.Region?>
                        <?import javafx.scene.control.Label?>
                        <?import javafx.scene.control.Button?>
                        <HBox xmlns="http://javafx.com/javafx" xmlns:fx="http://javafx.com/fxml" fx:id="%d" styleClass="usuarioItem">
                            <Label text="%s" styleClass="title-4"/>
                            <Region HBox.hgrow="ALWAYS" />
                            <Button text="Seguir" fx:id="btnSeguir" styleClass="accent"/>
                            <Button text="Seguindo" fx:id="btnDeixarSeguir" styleClass="ordinary"/>
                        </HBox>
                    """.formatted(usuario.getMatricula(), usuario.getNome()); // elemento com os dados do usuario recomendado
            FXMLLoader loader = new FXMLLoader(); // cria uma instancia do carregamento do FXML

            Parent item = loader.load(
                    new ByteArrayInputStream(itemUsuario.getBytes(StandardCharsets.UTF_8))
            ); // carrega o fxml a partir da string do elemento

            Button btnSeguir = (Button) loader.getNamespace().get("btnSeguir"); // recupera o botao de seguir do elemento
            Button btnDeixarSeguir = (Button) loader.getNamespace().get("btnDeixarSeguir"); // recupera o botao de deixar de seguir do elemento

            if(usuarioSessao.consultarSeguindo(usuario)) {
                // caso o usuario esteja seguindo
                btnSeguir.setManaged(false); // faz os outros elementos desconsiderar o botao de seguir
                btnSeguir.setVisible(false); // faz o botao de seguir ser invisivel para o usuario
            } else {
                // caso o usuario nao esteja seguindo
                btnDeixarSeguir.setManaged(false); // faz os outros elementos desconsiderar o botao de deixar de seguir
                btnDeixarSeguir.setVisible(false); // faz o botao de deixar de seguir ser invisivel para o usuario
            }

            item.setOnMouseClicked(event -> {
                try {
                    abrirContaPerfil(event);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }); // adiciona o evento que chama o metodo de abrir a tela de perfil ao clicar no elemento

            btnSeguir.setOnMouseClicked(event -> {
                try {
                    seguir(event);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }); // Adiciona o evento que chama o metodo de seguir usuario ao clicar no botao

            btnDeixarSeguir.setOnMouseClicked(event -> {
                try {
                    deixarSeguir(event);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }); // adiciona o evento que chama o metodo deixar de seguir ao clicar no botao
            usuarioList.getChildren().add(item); // adiciona o elemento no elemento de listagem de usuarios recomendados
        }
    }

    @FXML
    private void seguir(MouseEvent event) throws IOException {
        // segue um usuario recomendado

        Node elemento = (Node) event.getSource(); // recupera o elemento  clicado

        Button btnSeguir = (Button) elemento.getParent().lookup("#btnSeguir"); // busca o botao de seguir desse elemento
        Button btnDeixarSeguir = (Button) elemento.getParent().lookup("#btnDeixarSeguir"); // busca o botao de deixar de seguir desse elemento

        btnSeguir.setManaged(false); // faz os outros elementos desconsiderar o botao de seguir
        btnSeguir.setVisible(false); // faz o botao de seguir ser invisivel para o usuario
        btnDeixarSeguir.setManaged(true); // faz os outros elementos considerar o botao de deixar de seguir
        btnDeixarSeguir.setVisible(true); // faz o botao de deixar de seguir ser visivel para o usuario

        int id = Integer.parseInt(elemento.getParent().getId()); // recupera o fx:id (matricula da conta recomendada) do elemento

        usuarioSessao.seguir(id); // chama o metodo do model para seguir o usuario recomendado

        if(usuarioController.getStatus()) {
            // caso a tela de perfil esteja aberta, ela é recarregada com a informacao que o usuario sessao seguiu o usuario
            abrirConta();
        }
    }

    @FXML
    private void deixarSeguir(MouseEvent event) throws IOException {
        Node elemento = (Node) event.getSource();

        Button btnSeguir = (Button) elemento.getParent().lookup("#btnSeguir");
        Button btnDeixarSeguir = (Button) elemento.getParent().lookup("#btnDeixarSeguir");

        btnSeguir.setManaged(true); // faz os outros elementos considerar o botao de seguir
        btnSeguir.setVisible(true); // faz o botao de seguir ser visivel para o usuario
        btnDeixarSeguir.setManaged(false); // faz os outros elementos desconsiderar o botao de deixar de seguir
        btnDeixarSeguir.setVisible(false); // faz o botao de deixar de seguir ser invisivel para o usuario

        int id = Integer.parseInt(elemento.getParent().getId()); // recupera o fx:id (matricula do usuario recomendado) do elemento

        usuarioSessao.deixarSeguir(id); // chama o metodo do model para o usuario em sessao deixar de seguir o usuario

        if(usuarioController.getStatus()) {
            // caso a tela de perfil esteja aberta, ela é recarregada com a informacao que o usuario sessao deixou de seguir o usuario
            abrirConta();
        }
    }

    @FXML private void buscar() throws IOException {
        // metodo chamado ao usuario clicar no botao de buscar
        listarUsuarios(feed.consultarUsuarioPorNome(inNome.getText()));
    }

    @FXML private void contasRecomendadas() throws IOException {
        // lista as contas recomendadas do usuario sessao
        listarUsuarios(feed.getUsuariosRecomendados());
    }
}
