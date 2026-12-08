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

public class ControllerCadastroPessoais {
    // Controller para a pagina dos dados pessoais no Cadastro

    private Usuario usuario = new Usuario(); // Cria um atributo usuario

    @FXML private TextField inNome; // Atributo que referencia o campo nome
    @FXML private TextField inEmail; // Atributo que referencia o campo email
    @FXML private ComboBox<String> inGenero; // Atributo que referencia o campo genero
    @FXML private Spinner<Integer> inIdade; // Atributo que referencia o campo idade

    @FXML private ControllerMensagem mensagemController; // Cria um objeto para o Controller do Message

    @FXML
    public void initialize() {
        // Metodo chamado assim que abre o FXML

        inIdade.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        10, // Idade minima
                        100 // Idade maxima

                )
        ); // Adiciona valor minimo e maximo do campo Idade

        inGenero.getItems().addAll(
                "Homem cisgênero",
                "Mulher cisgênero",
                "Homem trans",
                "Mulher trans",
                "Pessoa não binária",
                "Pessoa agênero",
                "Pessoa bigênero",
                "Pessoa de gênero fluido",
                "Pessoa demigênero",
                "Pessoa pangênero",
                "Pessoa gênero neutro",
                "Pessoa gênero queer",
                "Travesti",
                "Identidade de gênero não listada",
                "Prefiro não informar"
        ); // Adiciona opcoes do campo genero

        mensagemController.ocultar(); // Oculta o componente mensagem
    }

    @FXML
    public void preencherCampos() {
        // caso o usuario ja tenha preenchido o campo dessa pagina, mantem o valor inserido pelo usuario
        inNome.setText(usuario.getNome());
        inEmail.setText(usuario.getEmail());
        inGenero.setValue(usuario.getGenero());
        inIdade.getValueFactory().setValue(usuario.getIdade());

    }

    @FXML
    public void abrirCadastroAcademico(ActionEvent event) throws IOException {
        // Metodo chamado para avancar para a proxima tela de cadastro

        FXMLLoader loader = new FXMLLoader(getClass().getResource(
                "/com/example/ufcgram/view/viewCadastroAcademico.fxml"
        )
        ); // Recupera o arquivo FXML

        Parent root = loader.load(); // Carrega o arquivo FXML

        ControllerCadastroAcademico controller = loader.getController(); // Pega o Controller do FXML
        controller.setConta(usuario); // Passa o objeto Conta para o Controller

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow(); // Pega a janela atual

        stage.getScene().setRoot(root); // Adicionar o FXMl à janela atual
    }

    @FXML
    public void abrirLogin(ActionEvent event) throws IOException {
        // Meotodo chamado no botao de voltar, esse metodo redireciona para a tela de Login

        FXMLLoader loader = new FXMLLoader(getClass().getResource(
                "/com/example/ufcgram/view/viewLogin.fxml"
        )
        ); // Abre o arquivo FXMl

        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene()
                .getWindow();

        stage.getScene().setRoot(root); // Adicionar o FXMl à janela
    }

    @FXML
    public void limpar() {
        // Metodo chamada ao clicar no botao "limpar"

        inNome.setText(""); // Retoma o valor do campo nome ao valor inicial
        inEmail.setText(""); // Retoma o valor do campo email ao valor inicial
        inGenero.setValue(""); // Retoma o valor do campo genero ao valor inicial
        inIdade.getValueFactory().setValue(10); // Retoma o valor do campo idade ao valor inicial
    }

    @FXML
    public void continuarCadastro(ActionEvent event) throws IOException {
        // Metodo chamado ao clicar em "Avançar"

        String nome, email, genero;
        int idade;

        nome = inNome.getText(); // Pega o valor do campo Nome
        email = inEmail.getText();  // Pega o valor do campo Email
        genero = inGenero.getValue();  // Pega o valor do campo Genero
        idade = inIdade.getValue();  // Pega o valor do campo Idade

        usuario.setNome(nome); // adiciona o valor do campo nome na instancia
        usuario.setEmail(email); // adiciona o valor do campo email na instancia
        usuario.setGenero(genero); // adiciona o valor do campo genero na instancia
        usuario.setIdade(idade); // adiciona o valor do campo idade na instancia
        abrirCadastroAcademico(event); // Abre a proxima pagina

    }

    @FXML
    public void setConta(Usuario usuario){
        // recebe um objeto e adicona como valor no atributo usuario

        this.usuario = usuario;
        preencherCampos();
    }
}

