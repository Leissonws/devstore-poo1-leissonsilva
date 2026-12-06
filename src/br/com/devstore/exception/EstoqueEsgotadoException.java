package br.com.devstore.exception;

public class EstoqueEsgotadoException extends Exception {

    private static final long serialVersionUID = 1L;

    public EstoqueEsgotadoException(String mensagem) {
        super(mensagem);
    }
}