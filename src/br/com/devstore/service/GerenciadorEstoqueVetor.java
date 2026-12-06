package br.com.devstore.service;

import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.model.Produto;

import java.util.Arrays;

public class GerenciadorEstoqueVetor {

    private Produto[] produtos;
    private int totalProdutos;

    public GerenciadorEstoqueVetor() {
        produtos = new Produto[100];
        totalProdutos = 0;
    }

    public void cadastrarProduto(Produto produto) {

        if (produto == null) {
            throw new IllegalArgumentException(
                    "O produto não pode ser nulo.");
        }

        if (totalProdutos >= produtos.length) {
            throw new IllegalArgumentException(
                    "Capacidade máxima do vetor atingida.");
        }

        for (int i = 0; i < totalProdutos; i++) {
            if (produtos[i].getCodigo() == produto.getCodigo()) {
                throw new IllegalArgumentException(
                        "Já existe um produto com esse código.");
            }
        }

        produtos[totalProdutos] = produto;
        totalProdutos++;
    }

    // Busca linear diretamente no vetor
    public Produto buscarProdutoPorCodigo(int codigo)
            throws CodigoInvalidoException {

        for (int i = 0; i < totalProdutos; i++) {

            if (produtos[i].getCodigo() == codigo) {
                return produtos[i];
            }
        }

        throw new CodigoInvalidoException(
                "Produto com código " + codigo + " não encontrado.");
    }

    public Produto[] listarProdutos() {
        return Arrays.copyOf(produtos, totalProdutos);
    }

    public void removerProdutoPorCodigo(int codigo)
            throws CodigoInvalidoException {

        int posicao = -1;

        for (int i = 0; i < totalProdutos; i++) {
            if (produtos[i].getCodigo() == codigo) {
                posicao = i;
                break;
            }
        }

        if (posicao == -1) {
            throw new CodigoInvalidoException(
                    "Produto com código " + codigo + " não encontrado.");
        }

        for (int i = posicao; i < totalProdutos - 1; i++) {
            produtos[i] = produtos[i + 1];
        }

        produtos[totalProdutos - 1] = null;
        totalProdutos--;
    }

    public int getTotalProdutos() {
        return totalProdutos;
    }
}