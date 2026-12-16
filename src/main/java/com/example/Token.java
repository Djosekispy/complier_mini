package com.example;

public final class Token {

    private final Tipo type;
    public final String lexema;
    public final int linha;
    
    public Token(Tipo type, String lexema, int linha) {
        this.type = type;
        this.lexema = lexema;
        this.linha = linha;
    }

    public Tipo getType() {
        return type;
    }

    public String getLexema() {
        return lexema;
    }

    public int getLinha() {
        return linha;
    }


    @Override
    public String toString(){
        return String.format("%-14s %s (linha %s)", type, lexema, linha);
    }
    


}
