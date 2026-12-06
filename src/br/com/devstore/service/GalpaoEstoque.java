package br.com.devstore.service;

import br.com.devstore.model.Produto;

public class GalpaoEstoque {

    private Produto[][] galpao;
    private int corredores;
    private int prateleiras;

    public GalpaoEstoque(int corredores, int prateleiras) {
        if (corredores <= 0 || prateleiras <= 0) {
            throw new IllegalArgumentException(
                    "Corredores e prateleiras devem ser maiores que zero.");
        }

        this.corredores = corredores;
        this.prateleiras = prateleiras;
        this.galpao = new Produto[corredores][prateleiras];
    }

    public int getCorredores() {
        return corredores;
    }

    public int getPrateleiras() {
        return prateleiras;
    }

    public void alocarProduto(Produto produto, int corredor, int prateleira) {
        validarPosicao(corredor, prateleira);

        if (produto == null) {
            throw new IllegalArgumentException("O produto não pode ser nulo.");
        }

        if (galpao[corredor][prateleira] != null) {
            throw new IllegalArgumentException("Essa posição já está ocupada.");
        }

        galpao[corredor][prateleira] = produto;
    }

    public void liberarPorCodigo(int codigo) {
        for (int i = 0; i < corredores; i++) {
            for (int j = 0; j < prateleiras; j++) {
                if (galpao[i][j] != null
                        && galpao[i][j].getCodigo() == codigo) {
                    galpao[i][j] = null;
                    return;
                }
            }
        }
    }

    public void exibirMapaGalpao() {
        System.out.println("\n========== MAPA DO GALPÃO ==========");

        for (int i = 0; i < corredores; i++) {
            System.out.print("Corredor " + (i + 1) + ": ");

            for (int j = 0; j < prateleiras; j++) {
                if (galpao[i][j] == null) {
                    System.out.print("[LIVRE] ");
                } else {
                    System.out.print("[OCUPADO] ");
                }
            }

            System.out.println();
        }

        System.out.println("====================================");
    }

    private void validarPosicao(int corredor, int prateleira) {
        if (corredor < 0 || corredor >= corredores
                || prateleira < 0 || prateleira >= prateleiras) {
            throw new IllegalArgumentException(
                    "Posição inválida no galpão.");
        }
    }
}