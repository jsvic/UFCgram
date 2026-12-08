package com.example.ufcgram.controller;

import com.example.ufcgram.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;

public class ControllerCadastroFinais {
    // controller da ultima pagina do cadastro

    private Usuario usuario; // objeto do cadastro

    @FXML
    private TextArea inDescricao; // Atributo que referencia o campo Descricao
    @FXML
    private PasswordField inSenha;  // Atributo que referencia o campo Senha
    @FXML
    private PasswordField inConfirmaSenha;  // Atributo que referencia o campo Confirmar Senha

    @FXML
    private ControllerMensagem mensagemController; // Cria um objeto para o Controller do Message

    @FXML
    public void preencherCampos() {
        inDescricao.setText(usuario.getBio());
        inSenha.setText(usuario.getSenha());
    }

    @FXML
    public void abrirLogin(ActionEvent event) throws IOException {
        // Metodo que redireciona para a pagina de dados finais do cadastro

        FXMLLoader loader = new FXMLLoader(getClass().getResource(
                "/com/example/ufcgram/view/viewLogin.fxml"
        )
        ); // Abre o arquivo FXML

        Parent root = loader.load(); // carrega o fxml

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow(); // recupera a janela atual

        ControllerLogin controller = loader.getController(); // Armazena o controller do FXMl
        controller.abrirMesagemCadastro(); // Carrega a mensagem de criacao de conta na tela de login

        stage.getScene().setRoot(root); // Adiona o arquino na janela atual
    }

    @FXML
    public void abrirCadastroAcademico(ActionEvent event) throws IOException {
        // Meotodo chamado no botao de voltar, esse metodo redireciona para a tela de cadastro de dados academicos

        FXMLLoader loader = new FXMLLoader(getClass().getResource(
                "/com/example/ufcgram/view/viewCadastroAcademico.fxml"
        )
        ); // Abre o arquivo FXML

        Parent root = loader.load(); // Carrega o arquivo FXML

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow(); // Recupera a janela atual

        // inserindo os valores para o objeto, pois nao possui mais um botao de avançar
        usuario.setBio(inDescricao.getText()); // insere o valor do campo Descricao no objeto
        usuario.setSenha(inSenha.getText());  // insere o valor do campo Senha no objeto

        ControllerCadastroAcademico controller = loader.getController(); // Armazena o controller do FXMl
        controller.setConta(usuario); // Passa o objeto Conta para o Controller

        stage.getScene().setRoot(root); // Adiona o arquino na janela
    }

    @FXML
    public void limpar() {
        // metodos chamado pelo botao limpar, volta o valor padrao nos campos

        inDescricao.setText(""); // Retoma o valor do campo descricao ao valor inicial
        inSenha.setText(""); // Retoma o valor do campo senha ao valor inicial
        inConfirmaSenha.setText(""); // Retoma o valor do campo confirmar senha ao valor inicial
    }

    @FXML
    public void cadastrar(ActionEvent event) {
        // Metodo chamado ao clicar no botao "Cadastrar"

        String bio, senha, confirmarSenha;

        bio = inDescricao.getText(); // Pega o valor do campo Descricao
        senha = inSenha.getText();  // Pega o valor do campo Senha
        confirmarSenha = inConfirmaSenha.getText();  // Pega o valor do campo Confirmar Senha

        try {
            // Verifica se o objeto Usuario foi recebido.
            if (this.usuario == null) {
                throw new RuntimeException(
                        "Não foi possível concluir o cadastro. Volte e preencha os dados novamente." // erro caso o controller academico nao passe o objeto
                );
            }
            //Adiciona a descrição ao usuário.
            this.usuario.setBio(bio);
            this.usuario.setSenha(senha);

            //Encaminha os dados para o Model e, posteriormente, para o Service.
            this.usuario.criarUsuario(this.usuario, senha, confirmarSenha);
            abrirLogin(event);

        } catch (Exception e) {
            mensagemController.exibir(
                    "Erro no Cadastro",
                    extrairMensagem(e),
                    "danger"
            ); // caso tenha algum erro, exibe o erro para o usuario
        }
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

    @FXML
    public void setConta(Usuario usuario) {
        this.usuario = usuario;
        preencherCampos();
    }

}
