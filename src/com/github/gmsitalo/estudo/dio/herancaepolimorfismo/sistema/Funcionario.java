package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.sistema;

public abstract class Funcionario {
    private String nome;
    private String email;
    private String senha;
    private boolean logged;

    public Funcionario(String nome, String email, String senha) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email é obrigatório.");
        }
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Senha é obrigatória.");
        }
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.logged = false;
    }

    public void login(String email, String senha) {
        if (this.logged) {
            throw new IllegalStateException("Usuário já está autenticado.");
        }
        if (email == null || senha == null) {
            throw new IllegalArgumentException("Email e senha devem ser preenchidos.");
        }
        if (!this.email.equals(email) || !this.senha.equals(senha)) {
            throw new IllegalArgumentException("Email ou senha inválidos.");
        }
        this.logged = true;
    }

    public void logoff() {
        validarAutenticacao();
        this.logged = false;
    }

    public void alterarSenha(String novaSenha) {
        validarAutenticacao();
        if (novaSenha == null || novaSenha.isBlank()) {
            throw new IllegalArgumentException("A nova senha não pode ser vazia.");
        }
        this.senha = novaSenha;
    }

    public void alterarDados(String novoNome, String novoEmail) {
        validarAutenticacao();
        if (novoNome == null || novoNome.isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        if (novoEmail == null || novoEmail.isBlank()) {
            throw new IllegalArgumentException("Email não pode ser vazio.");
        }
        this.nome = novoNome;
        this.email = novoEmail;
    }

    protected void validarAutenticacao() {
        if (!this.logged) {
            throw new IllegalStateException("Acesso negado: realize o login primeiro.");
        }
    }
    
    public String getNome() {
        validarAutenticacao();
        return nome;
    }

    public void setNome(String nome) {
        validarAutenticacao();
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        this.nome = nome;
    }

    public String getEmail() {
        validarAutenticacao();
        return email;
    }

    public void setEmail(String email) {
        validarAutenticacao();
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email é obrigatório.");
        }
        this.email = email;
    }

    public boolean isLogged() {
        return logged;
    }

    public abstract boolean isAdministrador();
}