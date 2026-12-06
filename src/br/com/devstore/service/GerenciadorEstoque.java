package br.com.devstore.service;

import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.exception.EstoqueEsgotadoException;
import br.com.devstore.model.Produto;

import java.util.ArrayList;

public class GerenciadorEstoque {

    private ArrayList<Produto> produtos;

    public GerenciadorEstoque() {
        produtos = new ArrayList<>();
    }

    public void cadastrarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto não pode ser nulo.");
        }

        for (Produto p : produtos) {
            if (p.getCodigo() == produto.getCodigo()) {
                throw new IllegalArgumentException(
                        "Já existe um produto com esse código.");
            }
        }

        produtos.add(produto);
    }

    public ArrayList<Produto> listarProdutos() {
        return new ArrayList<>(produtos);
    }

    public Produto buscarProdutoPorCodigo(int codigo)
            throws CodigoInvalidoException {

        for (Produto produto : produtos) {
            if (produto.getCodigo() == codigo) {
                return produto;
            }
        }

        throw new CodigoInvalidoException(
                "Não foi encontrado produto com o código " + codigo + ".");
    }

    public void removerProdutoPorCodigo(int codigo)
            throws CodigoInvalidoException {

        Produto produto = buscarProdutoPorCodigo(codigo);
        produtos.remove(produto);
    }

    public void venderProduto(int codigo, int quantidade)
            throws CodigoInvalidoException, EstoqueEsgotadoException {

        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade da venda deve ser maior que zero.");
        }

        Produto produto = buscarProdutoPorCodigo(codigo);

        if (produto.getQuantidade() < quantidade) {
            throw new EstoqueEsgotadoException(
                    "Quantidade insuficiente no estoque.");
        }

        produto.setQuantidade(produto.getQuantidade() - quantidade);
    }

    public void ordenarEstoquePorPreco() {
        Produto[] vetor = paraVetor();
        OrdenadorEstoque.ordenarPorPreco(vetor);
        produtos.clear();

        for (Produto produto : vetor) {
            produtos.add(produto);
        }
    }

    public void ordenarEstoquePorNome() {
        Produto[] vetor = paraVetor();
        OrdenadorEstoque.ordenarPorNome(vetor);
        produtos.clear();

        for (Produto produto : vetor) {
            produtos.add(produto);
        }
    }

    public Produto[] paraVetor() {
        return produtos.toArray(new Produto[0]);
    }

    public void carregarProdutos(ArrayList<Produto> lista) {
        if (lista == null) {
            return;
        }

        produtos.clear();

        for (Produto produto : lista) {
            if (produto != null) {
                produtos.add(produto);
            }
        }
    }

    public int getTotalProdutos() {
        return produtos.size();
    }
}