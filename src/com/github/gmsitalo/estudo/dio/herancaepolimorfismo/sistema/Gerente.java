package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.sistema;

public class Gerente extends Funcionario{

    public Gerente(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    @Override
    public boolean isAdministrador() {
        return true;
    }
}
