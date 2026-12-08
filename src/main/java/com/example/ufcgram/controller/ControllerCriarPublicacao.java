package com.example.ufcgram.controller;

import com.example.ufcgram.model.PublicacaoEvento;
import com.example.ufcgram.model.PublicacaoTexto;
import com.example.ufcgram.model.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.time.LocalDate;

public class ControllerCriarPublicacao {
    // controller para a tela de criar post
    @FXML private VBox createPublicacao;  // elemento pai
    @FXML private VBox formEvento; // form para um post evento
    @FXML private VBox formTexto; // form para um post texto

    @FXML ToggleGroup inTipo; // campo do tipo
    @FXML RadioButton rdTexto; // campo da opcao texto
    @FXML RadioButton rdEvento; // campo da opcao evento
    @FXML TextArea inTexto; // campo do texto para um post texto
    @FXML TextField inTitulo; // campo titulo
    @FXML TextField inLocal; // campo local
    @FXML DatePicker inData; // campo data
    @FXML TextArea inDescricao; // campo descricao


    private Usuario usuarioSessao; // usuario em sessao
    private ControllerNavBar controllerNavBar; // controller do componente navbar
    private ControllerMensagem mensagemController; //

    private boolean status = false; // status se esta aberto ou fechado

    public void fechar() {
        // fecha a tela de criacao de post
        status = false;

        createPublicacao.setManaged(status);
        createPublicacao.setVisible(status);
    }

    public void abrir() {
        // abre a tela de criacao de post
        status = true;

        createPublicacao.setManaged(status);
        createPublicacao.setVisible(status);
    }

    @FXML public void mostrarForm() {
        // a partir da opcao selecionada, exibe o form escolhido
        Toggle toggle = inTipo.getSelectedToggle(); // recupera o elemento da escolha

        if(toggle != null) {
            RadioButton opcao = (RadioButton) toggle; // recupera o elemento da opcao
            if(opcao == rdEvento) {
                mostrarFormEvento();
            } else {
                mostrarFormTexto();
            }
        }
    }

    @FXML public void mostrarFormTexto() {
        // esconde o form evento e exibe o texto
        formEvento.setManaged(false);
        formEvento.setVisible(false);
        formTexto.setManaged(true);
        formTexto.setVisible(true);
    }

    @FXML public void mostrarFormEvento() {
        // esconde o form texto e exibe o evento
        formTexto.setManaged(false);
        formTexto.setVisible(false);
        formEvento.setManaged(true);
        formEvento.setVisible(true);
    }

    @FXML public void limpar() {
        // limpa todos os campos
        inTexto.setText("");
        inTitulo.setText("");
        inLocal.setText("");
        inData.setValue(null);
        inDescricao.setText("");
    }

    @FXML public void criar() {
        // cria a publicacao do tipo que o usuario escolheu
        Toggle toggle = inTipo.getSelectedToggle();
        if(toggle != null) {
            RadioButton opcao = (RadioButton) toggle;

            if (opcao == rdEvento) {
                try {
                    criarEvento();
                    mensagemController.exibir(
                            "Publicação Criada",
                            "Publicação evento foi criada com sucesso.",
                            "accent"
                    );
                    controllerNavBar.abrirFeed(); // fecha a pagina e abre a listagem dos posts recomendados
                } catch (Exception e) {
                    mensagemController.exibir(
                            "Erro na Criação de Publicação",
                            extrairMensagem(e),
                            "danger"
                    );
                }
            } else {
                try {
                    criarTexto();
                    mensagemController.exibir(
                            "Publicação Criada",
                            "Publicação texto foi criada com sucesso.",
                            "accent"
                    );
                    controllerNavBar.abrirFeed(); // fecha a pagina e abre a listagem dos posts recomendados
                } catch (Exception e) {
                    mensagemController.exibir(
                            "Erro na Criação de Publicação",
                            extrairMensagem(e),
                            "danger"
                    );
                }
            }

        }
    }

    @FXML public void criarEvento() {
        // cria o post evento
        String titulo, local, descricao;
        LocalDate data;

        titulo = inTitulo.getText(); // recupera o valor do campo titulo
        local = inLocal.getText(); // recupera o valor do campo local
        descricao = inDescricao.getText(); // recupera o valor do campo descricao
        data = inData.getValue(); // recupera o valor do campo data

        try {
            PublicacaoEvento publicacao = new PublicacaoEvento(usuarioSessao.getMatricula(), titulo, descricao, local, data);
            publicacao.divulgar(); //uso da interface
            limpar();
            fechar();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML public void criarTexto() {
        // cria o post texto
        String texto;

        texto = inTexto.getText(); // recupera o valor do campo texto

        try {
            PublicacaoTexto publicacao = new PublicacaoTexto(usuarioSessao.getMatricula(), texto);
            publicacao.divulgar(); //uso da interface
            limpar();
            fechar();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    public boolean getStatus() {
        // retorna se a tela esta aberta ou nao
        return status;
    }

    public void setUsuarioSessao(Usuario usuarioSessao) {
        // recebe o usuario em sessao
        this.usuarioSessao = usuarioSessao;
    }

    public void setControllers(ControllerNavBar controllerNavBar, ControllerMensagem controllerMensagem) {
        // recebe os controllers
        this.controllerNavBar = controllerNavBar;
        this.mensagemController = controllerMensagem;
    }

    //Metodo de extração de mensagem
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
