package br.com.devstore.main;

import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.exception.EstoqueEsgotadoException;
import br.com.devstore.interfaces.Promocional;
import br.com.devstore.model.Eletronico;
import br.com.devstore.model.Produto;
import br.com.devstore.model.Vestuario;
import br.com.devstore.repository.PersistenciaArquivo;
import br.com.devstore.service.GalpaoEstoque;
import br.com.devstore.service.GerenciadorEstoque;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class PrincipalDevStore {

    private static final String ARQUIVO = "dados/estoque_devstore.txt";

    private static final Scanner entrada = new Scanner(System.in);
    private static final GerenciadorEstoque estoque = new GerenciadorEstoque();
    private static final GalpaoEstoque galpao = new GalpaoEstoque(3, 4);
    private static final PersistenciaArquivo persistencia =
            new PersistenciaArquivo(ARQUIVO);

    public static void main(String[] args) {
        carregarDados();

        int opcao;

        do {
            exibirMenu();
            opcao = lerInt("Escolha uma opção: ");
            executar(opcao);

        } while (opcao != 0);

        System.out.println("Encerrando o DevStore. Até logo!");
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("========== DEVSTORE - GESTÃO DE ESTOQUE ==========");
        System.out.println(" 1 - Cadastrar eletrônico");
        System.out.println(" 2 - Cadastrar vestuário");
        System.out.println(" 3 - Listar estoque");
        System.out.println(" 4 - Buscar produto por código");
        System.out.println(" 5 - Remover produto por código");
        System.out.println(" 6 - Vender produto");
        System.out.println(" 7 - Simular cupom de desconto");
        System.out.println(" 8 - Gerar nota fiscal");
        System.out.println(" 9 - Ordenar por preço (Bubble Sort)");
        System.out.println("10 - Ordenar por nome (Selection Sort)");
        System.out.println("11 - Demonstração de polimorfismo");
        System.out.println("12 - Mapa do galpão");
        System.out.println("13 - Alocar produto no galpão");
        System.out.println(" 0 - Sair");
        System.out.println("==================================================");
    }

    private static void executar(int opcao) {
        try {
            switch (opcao) {
                case 1:
                    cadastrarEletronico();
                    break;
                case 2:
                    cadastrarVestuario();
                    break;
                case 3:
                    listarEstoque();
                    break;
                case 4:
                    buscarProduto();
                    break;
                case 5:
                    removerProduto();
                    break;
                case 6:
                    venderProduto();
                    break;
                case 7:
                    simularCupom();
                    break;
                case 8:
                    gerarNotaFiscal();
                    break;
                case 9:
                    ordenarPorPreco();
                    break;
                case 10:
                    ordenarPorNome();
                    break;
                case 11:
                    demonstrarPolimorfismo();
                    break;
                case 12:
                    galpao.exibirMapaGalpao();
                    break;
                case 13:
                    alocarNoGalpao();
                    break;
                case 0:
                    persistir();
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } catch (CodigoInvalidoException | EstoqueEsgotadoException e) {
            System.out.println("Operação não realizada: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Dado inválido: " + e.getMessage());

        } catch (RuntimeException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
    }

    private static void cadastrarEletronico()
            throws CodigoInvalidoException {

        int codigo = lerInt("Código: ");
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preço base (R$): ");
        int qtd = lerInt("Quantidade: ");
        int garantia = lerInt("Garantia (meses): ");
        int voltagem = lerInt("Voltagem (110 ou 220): ");

        Eletronico produto = new Eletronico(
                codigo, nome, preco, qtd, garantia, voltagem);

        estoque.cadastrarProduto(produto);

        System.out.println("Eletrônico cadastrado com sucesso!");
        persistir();
    }

    private static void cadastrarVestuario()
            throws CodigoInvalidoException {

        int codigo = lerInt("Código: ");
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preço base (R$): ");
        int qtd = lerInt("Quantidade: ");
        String tamanho = lerTexto("Tamanho (P/M/G): ");
        String cor = lerTexto("Cor: ");
        String material = lerTexto("Material: ");
        double desconto = lerDouble("Desconto promocional (%): ");

        Vestuario produto = new Vestuario(
                codigo, nome, preco, qtd,
                tamanho, cor, material, desconto);

        estoque.cadastrarProduto(produto);

        System.out.println("Vestuário cadastrado com sucesso!");
        persistir();
    }

    private static void listarEstoque() {
        List<Produto> lista = estoque.listarProdutos();

        if (lista.isEmpty()) {
            System.out.println("Estoque vazio.");
            return;
        }

        System.out.println("--- Estoque (" + estoque.getTotalProdutos()
                + " produtos) ---");

        for (Produto p : lista) {
            System.out.println(p);
        }
    }

    private static void buscarProduto()
            throws CodigoInvalidoException {

        Produto p = estoque.buscarProdutoPorCodigo(
                lerInt("Código a buscar: "));

        System.out.println("Encontrado: " + p);
    }

    private static void removerProduto()
            throws CodigoInvalidoException {

        int codigo = lerInt("Código a remover: ");

        Produto p = estoque.buscarProdutoPorCodigo(codigo);

        estoque.removerProdutoPorCodigo(codigo);
        galpao.liberarPorCodigo(p.getCodigo());

        System.out.println("Removido: " + p.getNome());
        persistir();
    }

    private static void venderProduto()
            throws CodigoInvalidoException, EstoqueEsgotadoException {

        int codigo = lerInt("Código do produto: ");
        int qtd = lerInt("Quantidade: ");

        Produto p = estoque.buscarProdutoPorCodigo(codigo);

        double total = p.calcularPrecoFinal() * qtd;

        estoque.venderProduto(codigo, qtd);

        System.out.println("Venda realizada! Total: "
                + Produto.moeda(total));

        persistir();
    }

    private static void simularCupom()
            throws CodigoInvalidoException {

        Produto p = estoque.buscarProdutoPorCodigo(
                lerInt("Código do produto: "));

        double percentual = lerDouble("Percentual do cupom (%): ");

        if (p instanceof Promocional) {
            double novo = ((Promocional) p)
                    .aplicarCupomDesconto(percentual);

            System.out.println("Preço final sem cupom: "
                    + Produto.moeda(p.calcularPrecoFinal()));

            System.out.println("Preço final com cupom: "
                    + Produto.moeda(novo));

        } else {
            System.out.println("Este produto não aceita cupom.");
        }
    }

    private static void gerarNotaFiscal()
            throws CodigoInvalidoException {

        Produto p = estoque.buscarProdutoPorCodigo(
                lerInt("Código do produto: "));

        System.out.println(p.gerarNotaFiscal());
    }

    private static void ordenarPorPreco() {
        System.out.println("ANTES da ordenação:");
        listarEstoque();

        estoque.ordenarEstoquePorPreco();

        System.out.println("DEPOIS (preço final crescente - Bubble Sort):");
        listarEstoque();
    }

    private static void ordenarPorNome() {
        System.out.println("ANTES da ordenação:");
        listarEstoque();

        estoque.ordenarEstoquePorNome();

        System.out.println("DEPOIS (ordem alfabética - Selection Sort):");
        listarEstoque();
    }

    private static void demonstrarPolimorfismo() {
        Produto[] vetor = estoque.paraVetor();

        if (vetor.length == 0) {
            System.out.println(
                    "Cadastre produtos antes de rodar a demonstração.");
            return;
        }

        for (Produto p : vetor) {
            System.out.println(p.getNome() + " -> preço final "
                    + Produto.moeda(p.calcularPrecoFinal()));

            if (p instanceof Eletronico) {
                Eletronico e = (Eletronico) p;

                System.out.println("   (eletrônico) voltagem "
                        + e.getVoltagem() + "V, garantia "
                        + e.getGarantiaMeses() + " meses");

            } else if (p instanceof Vestuario) {
                Vestuario v = (Vestuario) p;

                System.out.println("   (vestuário) tamanho "
                        + v.getTamanho() + ", " + v.getCor()
                        + ", " + v.getMaterial());
            }
        }
    }

    private static void alocarNoGalpao()
            throws CodigoInvalidoException {

        Produto p = estoque.buscarProdutoPorCodigo(
                lerInt("Código do produto: "));

        int corredor = lerInt(
                "Corredor (1 a " + galpao.getCorredores() + "): ");

        int prateleira = lerInt(
                "Prateleira (1 a " + galpao.getPrateleiras() + "): ");

        galpao.alocarProduto(p, corredor - 1, prateleira - 1);

        System.out.println("'" + p.getNome()
                + "' alocado no galpão.");
    }

    private static void carregarDados() {
        estoque.carregarProdutos(persistencia.carregar());

        for (String aviso : persistencia.getAvisos()) {
            System.out.println("Aviso: " + aviso);
        }

        System.out.println(estoque.getTotalProdutos()
                + " produto(s) carregado(s) de " + ARQUIVO);
    }

    private static void persistir() {
        persistencia.salvar(estoque.listarProdutos());

        for (String aviso : persistencia.getAvisos()) {
            System.out.println("Aviso: " + aviso);
        }
    }

    private static String lerLinha(String mensagem) {
        System.out.print(mensagem);

        try {
            return entrada.nextLine();

        } catch (NoSuchElementException e) {
            persistir();
            System.out.println("\nEntrada encerrada. Dados salvos.");
            System.exit(0);
            return "";
        }
    }

    private static String lerTexto(String mensagem) {
        return lerLinha(mensagem);
    }

    private static int lerInt(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(
                        lerLinha(mensagem).trim());

            } catch (NumberFormatException e) {
                System.out.println(
                        "Entrada inválida: digite um número inteiro.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                return Double.parseDouble(
                        lerLinha(mensagem).trim().replace(',', '.'));

            } catch (NumberFormatException e) {
                System.out.println(
                        "Entrada inválida: digite um número (ex.: 199,90).");
            }
        }
    }
}