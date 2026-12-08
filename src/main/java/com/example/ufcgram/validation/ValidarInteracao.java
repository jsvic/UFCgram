package com.example.ufcgram.validation;

import com.example.ufcgram.model.Comentario;
import com.example.ufcgram.model.Curtida;

public class ValidarInteracao {

    private ValidarConta validarConta = new ValidarConta();

    public void validarIdPublicacao(int idPublicacao) {
        // verifica se o id da publicacao esta correto

        if (idPublicacao <= 0) {
            // verifica se o id da publicacao é negativo
            throw new IllegalArgumentException("Publicação inválida");
        }
    }

    public void validarCurtida(Curtida curtida) {
        // valida a curtida em uma publicacao

        if (curtida == null) {
            // caso o objeto da curtida seja nula
            throw new NullPointerException("Curtida inválida");
        }

        try {
            validarConta.validarMatricula(curtida.getMatriculaUsuario());
            validarIdPublicacao(curtida.getIdPublicacao());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e);
        }

    }

    public void validarComentario(Comentario comentario) {
        // valida o comentario em uma publicacao

        if (comentario == null) {
            // verifica se o objeto comentario é nulo
            throw new NullPointerException("Comentário inválido");
        }

        if(vazio(comentario.getTexto())) {
            // verifica se o texto do comentario é nulo
            throw new IllegalArgumentException("Comentários precisam de um texto");
        }

        if (comentario.getTexto().length() > 300) {
            // verifica se o texto do comentario é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Escreva um comentário de até 300 caracteres");
        }

        try {
            validarConta.validarMatricula(comentario.getMatriculaUsuario());
            validarIdPublicacao(comentario.getIdPublicacao());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e);
        }


    }

    //Metodo intermediário: retornar true se o texto for nulo ou estiver em branco

    private boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }
}
