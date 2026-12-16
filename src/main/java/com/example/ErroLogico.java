package com.example;

public class ErroLogico extends ErroCompililador {

    public ErroLogico(int linha, String mensagem){
        super("Léxico", linha, mensagem);

    }
}
