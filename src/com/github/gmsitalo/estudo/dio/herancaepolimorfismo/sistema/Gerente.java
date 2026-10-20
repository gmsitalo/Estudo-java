package com.github.gmsitalo.estudo.dio.herancaepolimorfismo.sistema;

import java.util.List;

public class Gerente extends Funcionario {

    public Gerente(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    @Override
    public boolean isAdministrador() {
        return true;
    }

    public void gerarRelatorioFinanceiro() {
        validarAutenticacao();
        System.out.println("Relatório financeiro consolidado gerado com sucesso pelo Gerente " + getNome());
    }

    public int consultarVendas(Vendedor vendedor) {
        validarAutenticacao();
        if (vendedor == null) {
            throw new IllegalArgumentException("Vendedor não informado.");
        }
        return vendedor.consultarVendas();
    }

    // Sobrecarga para consultar total da equipe
    public int consultarVendas(List<Vendedor> vendedores) {
        validarAutenticacao();
        if (vendedores == null) {
            throw new IllegalArgumentException("Lista de vendedores inválida.");
        }
        return vendedores.stream().mapToInt(Vendedor::getQuantidadeVendas).sum();
    }
}