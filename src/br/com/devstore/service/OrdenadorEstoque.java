package br.com.devstore.service;

import br.com.devstore.model.Produto;

public class OrdenadorEstoque {

    public static void ordenarPorPreco(Produto[] produtos) {
        if (produtos == null) {
            return;
        }

        for (int i = 0; i < produtos.length - 1; i++) {
            for (int j = 0; j < produtos.length - 1 - i; j++) {

                if (produtos[j].calcularPrecoFinal()
                        > produtos[j + 1].calcularPrecoFinal()) {

                    Produto temporario = produtos[j];
                    produtos[j] = produtos[j + 1];
                    produtos[j + 1] = temporario;
                }
            }
        }
    }

    public static void ordenarPorNome(Produto[] produtos) {
        if (produtos == null) {
            return;
        }

        for (int i = 0; i < produtos.length - 1; i++) {
            int menor = i;

            for (int j = i + 1; j < produtos.length; j++) {
                if (produtos[j].getNome()
                        .compareToIgnoreCase(produtos[menor].getNome()) < 0) {
                    menor = j;
                }
            }

            Produto temporario = produtos[i];
            produtos[i] = produtos[menor];
            produtos[menor] = temporario;
        }
    }
}