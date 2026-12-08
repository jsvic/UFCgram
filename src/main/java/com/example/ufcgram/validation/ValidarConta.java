package com.example.ufcgram.validation;

import com.example.ufcgram.model.Usuario;

import java.util.regex.Pattern;

public class ValidarConta {

    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    /*Expressão para validar o formato do e-mail.
     * Pattern.compile() compila uma expressão regular para que ela possa
     * ser utilizada posteriormente na verificação de um texto.
     * Significado das expressões:
     * ^          -> Indica o início do texto.
     * [\\w.+-]+  -> Permite letras, números, _, pontos, + e - antes do @.
     * @          -> Exige a presença do símbolo arroba.
     * [\\w-]+    -> Permite letras, números, _ e -.
     * (\\.[\\w-]+)+ -> Exige pelo menos um ponto seguido de caracteres válidos.
     * $          -> Indica o final do texto.
     * Exemplo válido: pessoa@gmail.com
     */
    private static final Pattern SEMESTRE = Pattern.compile("^\\d{4}\\.[12]$");

    /*Explicação da expressão:
     * ^       -> Indica o início do texto.
     * \\d     -> Representa um algarismo de 0 a 9.
     * {4}     -> Exige exatamente quatro algarismos.
     * \\.     -> Exige um ponto literal após o ano.
     * [12]    -> Permite somente os números 1 ou 2.
     * $       -> Indica o final do texto.
     *Exemplo válido: 2026.1
     */

    //Validar os dados de um usuário, no cadastro e na edição

    public void validarDados(Usuario usuario) {
        // valida os dados do usuario antes de cada operacao que o usuario fizer

        if (usuario == null) {
            // verifica se o usuario que esta realizando a operacao é nulo
            throw new NullPointerException("Usuário inválido");
        }

        if (usuario.getMatricula() < 100000 || usuario.getMatricula() > 999999) {
            // verifica se o usuario possui uma matricula com 6 digitos
            throw new IllegalArgumentException("A matrícula deve ter 6 dígitos");
        }

        if (vazio(usuario.getNome())) {
            // verifica se o usuario tem o nome preenchido
            throw new NullPointerException("Nome não pode ser vazio");
        }

        if(usuario.getNome().length() > 80) {
            // verifica se o nome do usuario é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Informe um nome válido (máximo de 80 caracteres)");
        }

        if (vazio(usuario.getEmail())) {
            // verifica se o usuario tem o email preenchido
            throw new NullPointerException("Email não pode ser vazio");
        }

        if(usuario.getEmail().length() > 150) {
            // verifica se o email do usuario é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Informe um email válido (máximo de 150 caracteres)");
        }

        if (!EMAIL.matcher(usuario.getEmail()).matches()) {
            // verifica se o formato do email esta correto ([usuario]@[dominio][extensao])
            throw new IllegalArgumentException("Informe um formato de email válido");
        }

        if (usuario.getIdade() < 10 || usuario.getIdade() > 100) {
            // verifica se a idade do usuario é válida (minimo de 10 anos até 100 anos)
            throw new IllegalArgumentException("Idade inválida");
        }

        if(vazio(usuario.getGenero())) {
            // verifica se o usuario possui o genero vazio
            throw new NullPointerException("Gênero do usuário vazio");
        }

        if (usuario.getGenero().length() > 50) {
            // verifica se o genero do usuario é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Selecione um gênero válido (máximo de 50 caracteres)");
        }

        if(vazio(usuario.getCurso())) {
            // verifica se o curso possui o genero vazio
            throw new NullPointerException("Curso do usuário vazio");
        }

        if (usuario.getCurso().length() > 150) {
            // verifica se o curso do usuario é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Selecione um curso válido (máximo de 150 caracteres)");
        }

        if(vazio(usuario.getCampus())) {
            // verifica se o campus possui o genero vazio
            throw new NullPointerException("Campus do usuário vazio");
        }

        if (usuario.getCampus().length() > 100) {
            // verifica se o campus do usuario é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Selecione um campus válido (máximo de 100 caracteres)");
        }

        if(vazio(usuario.getSemestreInicial())) {
            // verifica se o semetre inicial possui o genero vazio
            throw new NullPointerException("Semestre inicial do usuário vazio");
        }

        if (usuario.getSemestreInicial().length() > 6) {
            // verifica se o semetre inicial do usuario é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Selecione um semetre inicial válido (máximo de 6 caracteres)");
        }

        if(!SEMESTRE.matcher(usuario.getSemestreInicial()).matches()) {
            // verifica se o formato do semestre está adequado ao formato: [ano].[semestre do ano]
            throw new IllegalArgumentException("Selecione um semestre inicial válido");
        }

        if(vazio(usuario.getSenha())) {
            // verifica se o senha possui o senha vazio
            throw new NullPointerException("Senha do usuário vazio");
        }

        if (usuario.getSenha().length() > 255) {
            // verifica se a senha do usuario é compativel com o maximo de caracteres definido pelo banco de dados
            throw new IllegalArgumentException("Senha inválida");
        }
    }

    //Metodo auxiliar: retorna true se o texto for nulo ou estiver em branco

    private boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }

    public void validarSenha(String senha, String confirmarSenha) {
        // verifica se a senha e a confirmacao de senha sao iguais

        if (vazio(senha)) {
            // verifica se a senha é vazia
            throw new NullPointerException("A senha é obrigatória");
        }

        if(vazio(confirmarSenha)) {
            // verifica se a confirmacao da senha é vazia
            throw new NullPointerException("A confirmacao da senha é obrigatória");
        }

        if (!senha.equals(confirmarSenha)) {
            // verifica se a senha é igual a confirmacao de senha
            throw new IllegalArgumentException("As senhas não coincidem");
        }
    }

    public void validarMatricula(int matricula) {
        // verficia se a matricula esta no formato correto
        if (matricula < 100000 || matricula > 999999){
            // confere se a matricula possui 6 digitos
            throw new IllegalArgumentException("A matricula deve ter 6 dígitos.");
        }
    }
}
