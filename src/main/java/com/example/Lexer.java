package com.example;

import java.util.Collections;
import java.util.HashMap;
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


}
