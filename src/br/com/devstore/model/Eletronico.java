package br.com.devstore.model;

import br.com.devstore.interfaces.Promocional;

public class Eletronico extends Produto implements Promocional {

    public static final double TAXA_IMPOSTO = 0.15;
    public static final double TAXA_GARANTIA_ESTENDIDA_MES = 0.01;
    public static final int GARANTIA_BASICA_MESES = 12;
    public static final double CUPOM_MAXIMO = 20.0;

    private int garantiaMeses;
    private int voltagem;

    public Eletronico(int codigo, String nome, double precoBase, int quantidade,
                      int garantiaMeses, int voltagem) {
        super(codigo, nome, precoBase, quantidade);
        setGarantiaMeses(garantiaMeses);
        setVoltagem(voltagem);
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        if (garantiaMeses < 0) {
            throw new IllegalArgumentException("A garantia não pode ser negativa.");
        }
        this.garantiaMeses = garantiaMeses;
    }

    public int getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(int voltagem) {
        if (voltagem != 110 && voltagem != 220) {
            throw new IllegalArgumentException("A voltagem deve ser 110 ou 220.");
        }
        this.voltagem = voltagem;
    }

    @Override
    public String getTipo() {
        return "Eletrônico";
    }

    @Override
    public double calcularPrecoFinal() {
        double imposto = getPrecoBase() * TAXA_IMPOSTO;
        int mesesExtras = Math.max(0, garantiaMeses - GARANTIA_BASICA_MESES);
        double garantiaExtra = getPrecoBase() * TAXA_GARANTIA_ESTENDIDA_MES * mesesExtras;
        return getPrecoBase() + imposto + garantiaExtra;
    }

    @Override
    public double aplicarCupomDesconto(double percentual) {
        if (percentual < 0 || percentual > CUPOM_MAXIMO) {
            throw new IllegalArgumentException(
                    "Cupom para eletrônicos deve estar entre 0% e " + (int) CUPOM_MAXIMO + "%.");
        }
        return calcularPrecoFinal() * (1 - percentual / 100.0);
    }

    @Override
    public String gerarNotaFiscal() {
        return "===== NOTA FISCAL - DEVSTORE =====\n"
                + "Produto : " + getNome() + " (cód. " + getCodigo() + ")\n"
                + "Tipo    : " + getTipo() + " | " + voltagem + "V | garantia " + garantiaMeses + " meses\n"
                + "Base    : " + moeda(getPrecoBase()) + "\n"
                + "Imposto : " + (int) (TAXA_IMPOSTO * 100) + "%\n"
                + "TOTAL   : " + moeda(calcularPrecoFinal()) + "\n"
                + "==================================";
    }
}