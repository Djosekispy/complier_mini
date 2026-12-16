package com.example;

import java.util.function.Predicate;

public class LeitorFonte {

    private final char FIM = '\0';

    private final String texto;
    private int posicao = 0;
    private int linhaActual = 1;


    public LeitorFonte(String texto) {
        this.texto = texto;
    }


    public int getLinhaActual() {
        return linhaActual;
    }

    
    public boolean fimDoTexto(){
        return  posicao >= texto.length();
    }
    public char espiar(){
        return  fimDoTexto() ? FIM : texto.charAt(posicao);
    }

    public char avancar(){

        if(fimDoTexto()) return  FIM;

        char c = texto.charAt(posicao++);

        if(c == '\n') linhaActual++;

        return  c;

    }
    

    public  String lerEnquanto(Predicate<Character> predicado){

        StringBuilder resultado = new StringBuilder();

        while(!fimDoTexto() && predicado.test(espiar())){
            resultado.append(avancar());
        }


        return  resultado.toString();

    }
}
