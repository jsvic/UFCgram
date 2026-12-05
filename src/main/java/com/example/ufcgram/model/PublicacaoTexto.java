package com.example.ufcgram.model;

//Imports

import com.example.ufcgram.service.CadastroPublicacao;
import java.time.LocalDateTime;

//Classe PublicacaoTexto: publicação que contém apenas um texto.

public class PublicacaoTexto extends Publicacao {
    private String texto;

    //Construtor sem parâmetro:

    public PublicacaoTexto() {
        super();
    }

    //Construtor para criar uma publicação nova:

    public PublicacaoTexto(int matriculaCriador, String texto) {
        super(matriculaCriador);
        this.texto = texto;
    }

    //Construtor para montar uma publicação que veio do banco de dados:

    public PublicacaoTexto(int idPublicacao, String tipo, int matriculaCriador, LocalDateTime dataHoraCriacao, String texto) {
        super(idPublicacao, tipo, matriculaCriador, dataHoraCriacao);
        this.texto = texto;
    }

    //Sobrescrita dos métodos abstratos de Publicacao.

    @Override
    public void divulgar() {
        CadastroPublicacao service = new CadastroPublicacao();
        service.criarPublicacaoTexto(this);
    }

    @Override
    public void editarDivulgacao() {
        CadastroPublicacao service = new CadastroPublicacao();
        service.editarPublicacaoTexto(this);
    }

    //Getter

    public String getTexto() {
        return texto;
    }

    //Setter

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
