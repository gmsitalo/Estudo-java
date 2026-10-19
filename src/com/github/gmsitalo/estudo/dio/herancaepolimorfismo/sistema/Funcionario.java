package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.sistema;

public abstract class Funcionario {
    private String nome, email, senha;
    private boolean logged;

    public Funcionario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.logged = false;
    }

    public String getNome() throws IllegalAccessException {
        if (!this.isLogged()) {
            throw new IllegalAccessException("Realize o login.");
        }
        return nome;
    }

    public String getEmail() throws IllegalAccessException {
        if (!this.isLogged()) {
            throw new IllegalAccessException("Realize o login.");
        }

        return email;
    }

    public void setNome(String nome) throws IllegalAccessException {
        if (!this.isLogged()) {
            throw new IllegalAccessException("Realize o login.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O email é obrigatório.");
        }
        this.nome = nome;
    }

    public void setEmail(String email) {
        if (!this.isLogged()) {
            System.out.println("Realize o login.");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O email é obrigatório.");
        }
        this.email = email;
    }

    public void alterarSenha(String senha) {
        if (!this.isLogged()) System.out.println("Realize o login.");
        if (senha == null || senha.isBlank()) throw new IllegalArgumentException("Senha é obrigatória.");
        this.senha = senha;
    }

    public void login(String email, String senha) throws IllegalAccessException {
        if (this.isLogged()){
            throw new IllegalAccessException("Conta já logada.");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O email é obrigatório.");
        }
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Senha é obrigatória.");
        }
        if (!email.equals(this.email)) {
            System.out.println("Email incorreto.");
            return;
        }
        if (!senha.equals(this.senha)) {
            System.out.println("Senha incorreto.");
            return;
        }
        this.logged = true;
    }

    public void logoff() throws IllegalAccessException {
        if (!this.isLogged()) {
            throw new IllegalAccessException("A conta já está deslogada.");
        }
        this.logged = false;
    }

    public abstract boolean isAdministrador();

    public boolean isLogged() {
        return logged;
    }
}
