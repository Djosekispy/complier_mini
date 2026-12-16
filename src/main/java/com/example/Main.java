package com.example;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.nio.file.NoSuchFileException;

public class Main {

    private static  final String ARQUIVO_FONTE = "text.rp";

    private static String lerArquivo(Path caminho) throws IOException {
        return new String(Files.readAllBytes(caminho), StandardCharsets.UTF_8);
    }

    public static void main(String[] args) {
        
        Path caminho = Paths.get(ARQUIVO_FONTE);
        String codigo;

        try {
            codigo = lerArquivo(caminho);
        } catch (NoSuchFileException e) {
              System.err.println("Erro ao ler arquivo: " + e.getMessage());
            return;
        }catch(IOException e){
            System.err.println("Erro na leitura do arquivo: " + e.getMessage());
            return;
        }


        try {

            System.out.println("Análise Léxica");
            List<Token> tokens = new Lexer(codigo).analisar();

            for(Token token : tokens){
                System.out.println(token);
            }

            System.out.println(tokens.size() + " tokens encontrados");
            
        } catch (ErroCompililador e) {
            System.err.println("Erro durante a análise lexica: " + e.getMessage());
        }
    }
}