package com.example.ufcgram.validation;

import com.example.ufcgram.model.PublicacaoEvento;
import com.example.ufcgram.model.PublicacaoTexto;

import java.time.LocalDate;

public class ValidarPublicacao {
    //Instanciar para validar a matrícula

    private ValidarConta validarConta = new ValidarConta();

    //Publicações

    public void validarTexto(PublicacaoTexto publicacao) {
        // valida publicacoes do tipo texto

        if (publicacao == null) {
            // verifica se o objeto publicacao é nulo
            throw new NullPointerException("Publicação inválida");
        }

        if(vazio(publicacao.getTexto())) {
            // verifica se o texto da publicacao é nulo
            throw new NullPointerException("Publicações do tipo texto precisam de um texto");
        }

        if (publicacao.getTexto().length() > 500) {
            // verifica se o texto da publicacao é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Escreva um texto de até 500 caracteres");
        }

        try {
            validarConta.validarMatricula(publicacao.getMatriculaCriador());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public void validarEvento(PublicacaoEvento publicacao) {
        // valida publicacoes do tipo evento
        if (publicacao == null) {
            // verifica se o objeto publicacao é nulo
            throw new NullPointerException("Publicação inválida");
        }

        if (vazio(publicacao.getTitulo())) {
            // verifica se o titulo da publicacao esta vazio
            throw new NullPointerException("Publicações do tipo evento precisam de um titulo");
        }
        if(publicacao.getTitulo().length() > 100) {
            // verifica se o titulo da publicacao é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Informe um título de até 100 caracteres");
        }

        if(vazio(publicacao.getDescricao())) {
            // verifica se o descricao da publicacao esta vazio
            throw new NullPointerException("Publicações do tipo evento precisam de uma descricao");
        }

        if (publicacao.getDescricao().length() > 500) {
            // verifica se o descricao da publicacao é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Informe uma descrição de até 500 caracteres");
        }

        if(vazio(publicacao.getLocal())) {
            // verifica se o local da publicacao esta vazio
            throw new NullPointerException("Publicações do tipo evento precisam de um local");
        }

        if (publicacao.getLocal().length() > 100) {
            // verifica se o local da publicacao é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Informe um local de até 100 caracteres");
        }

        if (publicacao.getDataEvento() == null) {
            // verifica se a data do evento da publicacao esta vazio
            throw new IllegalArgumentException("Publicações do tipo evento precisam de uma data de evento");
        }

        if (publicacao.getDataEvento().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("A data do evento não pode ser anterior a hoje");
        }

        try {
            validarConta.validarMatricula(publicacao.getMatriculaCriador());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e);
        }
    }

    //Validar o id da publicação e a matrícula do criador (usado ao editar e excluir):

    public void validarIdentificacao(int idPublicacao, int matriculaCriador) {

        validarIdPublicacao(idPublicacao);
        validarConta.validarMatricula(matriculaCriador);
    }

    public void validarIdPublicacao(int idPublicacao) {

        if (idPublicacao <= 0) {
            throw new IllegalArgumentException("Publicação inválida");
        }
    }

    //Metodo intermediário: retornar true se o texto for nulo ou estiver em branco

    private boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }
}
