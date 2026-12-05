package com.example.ufcgram.model;

//Interface para as classes: Publicacao e Comentario
//Serve para conteúdos divulgados pelo usuário no UFCGram

public interface Divulgacao {

    //Criar divulgacao

    void divulgar();

    //Editar divulgacao

    void editarDivulgacao();

    //Excluir divulgacao

    Publicacao excluirDivulgacao();
}
