package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lexer {


    private static  final Map<String, Tipo> PALAVRAS_RESERVADAS;
    private static  final Map<String, Tipo> SIMBOLOS;

    static  {

        Map<String, Tipo> palavras_reservadas = new HashMap<>();
        palavras_reservadas.put("int", Tipo.INT);
        palavras_reservadas.put("float", Tipo.FLOAT);
        palavras_reservadas.put("print", Tipo.PRINT);

        PALAVRAS_RESERVADAS = Collections.unmodifiableMap(palavras_reservadas);

         Map<String, Tipo> simbolos = new HashMap<>();
         simbolos.put("+", Tipo.MAIS);
         simbolos.put("-", Tipo.MENOS);
         simbolos.put("/", Tipo.DIV);
         simbolos.put("*", Tipo.VEZES);
         simbolos.put("=", Tipo.IGUAL);
         simbolos.put(";", Tipo.PONTO_VIRG);
         simbolos.put("(", Tipo.ABRE_PAR);
         simbolos.put(")", Tipo.FECHA_PAR);

        SIMBOLOS = Collections.unmodifiableMap(simbolos);
    }

    private final LeitorFonte leitor;

    public Lexer(String textoFonte) {
        this.leitor = new LeitorFonte(textoFonte);
    }

    private Token lerSimbolo(){
        
         int linha = leitor.getLinhaActual();
         char simbolo = leitor.avancar();

         return  new Token(SIMBOLOS.get(String.valueOf(simbolo)), String.valueOf(simbolo),linha);
    }
   
    private Token lerNumero(){
        
        int linha = leitor.getLinhaActual();
        String texto = leitor.lerEnquanto(Caracter::eDigito);

        if(leitor.espiar() != '.'){
            return  new Token(Tipo.NUM_INT,texto,linha);
        }

        texto += leitor.avancar();

        if(!Caracter.eDigito(leitor.espiar())){
            throw new ErroLogico(linha,"Número decimal mal formado");
        }

        texto += leitor.lerEnquanto(Caracter::eDigito);

        return new Token(Tipo.NUM_FLOAT,texto,linha);
    }
    
    private void ignoreEspacos(){
        leitor.lerEnquanto(Caracter::eEspaco);
    }

    private Token lerIdentificador(){

        int linha = leitor.getLinhaActual();
        String texto = leitor.lerEnquanto(Caracter::eLetra);

        Tipo tipo = PALAVRAS_RESERVADAS.getOrDefault(texto,Tipo.ID);

        return new Token(tipo,texto, linha);
    }

    private Token proximoToken(){

        ignoreEspacos();

        if(leitor.fimDoTexto()){
            return new Token(Tipo.EOF, "",leitor.getLinhaActual());
        }

        char c = leitor.espiar();

        if(Caracter.eDigito(c)){
            return  lerNumero();
        }

        if(Caracter.eLetra(c)){
            return lerIdentificador();
        }

        if(SIMBOLOS.containsKey(String.valueOf(c))){
            return  lerSimbolo();
        }

        throw new ErroLogico(leitor.getLinhaActual(),"Caracter inesperado : " + c);
    }

   public List<Token> analisar(){
    
    List<Token> tokens = new ArrayList<>();
    Token token;
    do{
        token = proximoToken();
        tokens.add(token);
    }while(token.getType() != Tipo.EOF);

    return  tokens;
   }
    



}
