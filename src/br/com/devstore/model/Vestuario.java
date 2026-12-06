package br.com.devstore.model;

import br.com.devstore.interfaces.Promocional;

public class Vestuario extends Produto implements Promocional {

    public static final double CUPOM_MAXIMO = 50.0;

    private String tamanho;
    private String cor;
    private String material;
    private double descontoPromocional;

    public Vestuario(int codigo, String nome, double precoBase, int quantidade,
                     String tamanho, String cor, String material, double descontoPromocional) {
        super(codigo, nome, precoBase, quantidade);
        setTamanho(tamanho);
        setCor(cor);
        setMaterial(material);
        setDescontoPromocional(descontoPromocional);
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        if (tamanho == null) {
            throw new IllegalArgumentException("Informe o tamanho (P, M ou G).");
        }
        String t = tamanho.trim().toUpperCase();
        if (!t.equals("P") && !t.equals("M") && !t.equals("G")) {
            throw new IllegalArgumentException("O tamanho deve ser P, M ou G.");
        }
        this.tamanho = t;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = textoObrigatorio(cor, "A cor");
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = textoObrigatorio(material, "O material");
    }

    public double getDescontoPromocional() {
        return descontoPromocional;
    }

    public void setDescontoPromocional(double descontoPromocional) {
        if (Double.isNaN(descontoPromocional) || descontoPromocional < 0 || descontoPromocional > 100) {
            throw new IllegalArgumentException("O desconto promocional deve estar entre 0 e 100%.");
        }
        this.descontoPromocional = descontoPromocional;
    }

    private static String textoObrigatorio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " não pode ser vazio(a).");
        }
        if (valor.contains(";")) {
            throw new IllegalArgumentException(campo + " não pode conter o caractere ';'.");
        }
        return valor.trim();
    }

    @Override
    public String getTipo() {
        return "Vestuário";
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() * (1 - descontoPromocional / 100.0);
    }

    @Override
    public double aplicarCupomDesconto(double percentual) {
        if (percentual < 0 || percentual > CUPOM_MAXIMO) {
            throw new IllegalArgumentException(
                    "Cupom para vestuário deve estar entre 0% e " + (int) CUPOM_MAXIMO + "%.");
        }
        return calcularPrecoFinal() * (1 - percentual / 100.0);
    }

    @Override
    public String gerarNotaFiscal() {
        return "===== NOTA FISCAL - DEVSTORE =====\n"
                + "Produto : " + getNome() + " (cód. " + getCodigo() + ")\n"
                + "Tipo    : " + getTipo() + " | tam. " + tamanho + " | " + cor + " | " + material + "\n"
                + "Base    : " + moeda(getPrecoBase()) + "\n"
                + "Desconto: " + descontoPromocional + "%\n"
                + "TOTAL   : " + moeda(calcularPrecoFinal()) + "\n"
                + "==================================";
    }
}