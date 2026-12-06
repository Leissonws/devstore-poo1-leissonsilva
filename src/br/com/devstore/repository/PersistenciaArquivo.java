package br.com.devstore.repository;

import br.com.devstore.model.Eletronico;
import br.com.devstore.model.Produto;
import br.com.devstore.model.Vestuario;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaArquivo {

    private final String arquivo;
    private final ArrayList<String> avisos = new ArrayList<>();

    public PersistenciaArquivo(String arquivo) {
        this.arquivo = arquivo;
    }

    public ArrayList<String> getAvisos() {
        return new ArrayList<>(avisos);
    }

    public void salvar(List<Produto> produtos) {
        File destino = new File(arquivo);
        File pasta = destino.getParentFile();

        try {
            if (pasta != null) {
                pasta.mkdirs();
            }

            try (BufferedWriter escritor =
                         new BufferedWriter(new FileWriter(destino))) {

                for (Produto produto : produtos) {

                    if (produto instanceof Eletronico) {
                        Eletronico e = (Eletronico) produto;

                        escritor.write("E;" + e.getCodigo() + ";"
                                + e.getNome() + ";"
                                + e.getPrecoBase() + ";"
                                + e.getQuantidade() + ";"
                                + e.getGarantiaMeses() + ";"
                                + e.getVoltagem());

                    } else if (produto instanceof Vestuario) {
                        Vestuario v = (Vestuario) produto;

                        escritor.write("V;" + v.getCodigo() + ";"
                                + v.getNome() + ";"
                                + v.getPrecoBase() + ";"
                                + v.getQuantidade() + ";"
                                + v.getTamanho() + ";"
                                + v.getCor() + ";"
                                + v.getMaterial() + ";"
                                + v.getDescontoPromocional());
                    }

                    escritor.newLine();
                }
            }

        } catch (IOException e) {
            avisos.add("Erro ao salvar estoque: " + e.getMessage());
        }
    }

    public ArrayList<Produto> carregar() {
        ArrayList<Produto> produtos = new ArrayList<>();
        avisos.clear();

        File origem = new File(arquivo);

        if (!origem.exists()) {
            return produtos;
        }

        try (BufferedReader leitor =
                     new BufferedReader(new FileReader(origem))) {

            String linha;
            int numeroLinha = 0;

            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;

                try {
                    String[] dados = linha.split(";", -1);

                    String tipo = dados[0];
                    int codigo = Integer.parseInt(dados[1]);
                    String nome = dados[2];
                    double preco = Double.parseDouble(dados[3]);
                    int quantidade = Integer.parseInt(dados[4]);

                    if (tipo.equals("E") && dados.length == 7) {
                        int garantia = Integer.parseInt(dados[5]);
                        int voltagem = Integer.parseInt(dados[6]);

                        produtos.add(new Eletronico(
                                codigo, nome, preco, quantidade,
                                garantia, voltagem));

                    } else if (tipo.equals("V") && dados.length == 9) {
                        String tamanho = dados[5];
                        String cor = dados[6];
                        String material = dados[7];
                        double desconto = Double.parseDouble(dados[8]);

                        produtos.add(new Vestuario(
                                codigo, nome, preco, quantidade,
                                tamanho, cor, material, desconto));

                    } else {
                        throw new IllegalArgumentException(
                                "Formato de produto inválido.");
                    }

                } catch (RuntimeException e) {
                    avisos.add("Linha " + numeroLinha
                            + " ignorada: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            avisos.add("Erro ao carregar estoque: " + e.getMessage());
        }

        return produtos;
    }
}