package br.com.devstore.model;

import br.com.devstore.interfaces.Vendavel;

import java.util.Locale;

public abstract class Produto implements Vendavel {

    private static final Locale BR = Locale.forLanguageTag("pt-BR");

    private int codigo;
    private String nome;
    private double precoBase;
    private int quantidade;

    protected Produto(int codigo, String nome, double precoBase, int quantidade) {
        setCodigo(codigo);
        setNome(nome);
        setPrecoBase(precoBase);
        setQuantidade(quantidade);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("O código deve ser um inteiro positivo.");
        }
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        if (nome.contains(";")) {
            throw new IllegalArgumentException("O nome não pode conter o caractere ';'.");
        }
        this.nome = nome.trim();
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        if (Double.isNaN(precoBase) || Double.isInfinite(precoBase) || precoBase < 0) {
            throw new IllegalArgumentException("O preço base não pode ser negativo.");
        }
        this.precoBase = precoBase;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
        this.quantidade = quantidade;
    }

    public abstract String getTipo();

    @Override
    public abstract double calcularPrecoFinal();

    public static String moeda(double valor) {
        return String.format(BR, "R$ %,.2f", valor);
    }

    @Override
    public String toString() {
        return String.format(BR, "[%d] %-22s | %-10s | base %s | final %s | qtd %d",
                codigo, nome, getTipo(), moeda(precoBase), moeda(calcularPrecoFinal()), quantidade);
    }
}