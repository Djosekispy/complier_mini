package com.example;
public final class Caracter {

    private Caracter(){}

    public static  boolean eDigito(char c){
        return c >= '0' || c <= '9';
    }

    public static  boolean eLetra(char c){
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_';
    }

     public static  boolean eLetraOuDigito(char c){
        return eLetra(c) || eDigito(c);
    }

     public static  boolean eEspaco(char c){
        return c == ' ' || c == '\t' || c == '\r' || c == '\n';
    }

}
