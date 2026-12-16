package com.example;

public class ErroCompililador extends RuntimeException {

    private final String fase;
    private final int linha;

    public ErroCompililador(String fase, int linha, String mensagem) {
       super("erro" + fase + " (linha " + linha + ") : " + mensagem);
        this.fase = fase;
        this.linha = linha;
    }

    public String getFase() {
        return fase;
    }

    public int getLinha() {
        return linha;
    }

    
    

}
