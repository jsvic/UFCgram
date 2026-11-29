package com.example.ufcgram.model;

//imports

import com.example.ufcgram.service.Cadastro;

//Classe que representa cos dados pessoais do aluno.
//Essa classe é superclasse de Usuario

public class Aluno {
    //protected permite acesso pelas subclasses
    protected int matricula;
    protected String nome;
    protected String email;
    protected int idade;
    protected String genero;

        //Construtor sem parâmetro: permite criar o objeto e preencher seus dados posteriormente.
    public Aluno() {
    }

        //Construtor com parâmetro: inicializa os atributos no momento da criação.
    public Aluno(int matr, String nome, String email, int idade, String genero) {
        this.matricula = matr;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
        this.genero = genero;
    }
        //Metodo criar usuário: encaminha os dados para o service e atualiza os dados do objeto
    public void criarUsuario(Usuario usuario, String senha, String confirmarSenha) {
        Cadastro service = new Cadastro();
        service.criarUsuario(usuario, senha, confirmarSenha);
    }

        //Metodo editar usuário: encaminha a edição para o Service e atualiza os dados do objeto
    public void editarUsuario(Usuario usuario, String senha, String confirmarSenha) {

        Cadastro service = new Cadastro();
        service.editarUsuario(usuario, senha, confirmarSenha);

        //Atualiza os dados deste objeto após a edição bem-sucedida.
        copiarDados(usuario);
    }

        //Metodo de Excluir: so passa a matricula para o Service se o usuario marcou a confirmacao
    public void excluirUsuario(int matricula, boolean confirmacao) {
        if (!confirmacao) {
            throw new RuntimeException("Confirmação necessária: Marque a opção de confirmação para excluir a conta");
        }

        Cadastro service = new Cadastro();
        service.excluirUsuario(matricula);
    }

    //Metodo copiarDados: copia os dados pessoais editaveis (a matricula nao muda).
    //Usuario sobrescreve para copiar os demais
    //O metodo é protected porque será usado pela própria classe suas subclasses
    protected void copiarDados(Usuario outro) {
        this.nome = outro.getNome();
        this.email = outro.getEmail();
        this.idade = outro.getIdade();
        this.genero = outro.getGenero();
    }

    //Mecanismos de Encapsulamento:
    //Getters:

    public int getMatricula() {
        return matricula;
    }
    public String getNome() {
        return nome;
    }
    public String getEmail() {
        return email;
    }
    public int getIdade() {
        return idade;
    }
    public String getGenero() {
        return genero;
    }

    //Setters:

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
}
