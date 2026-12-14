package br.com.moraessite.maratonajava.estudando.Oexcecoes.exception.test;

import java.io.File;
import java.io.IOException;

public class ExceptionTest01 {
    static void main() {
        criarNovoArquivo();
    }

    public static void criarNovoArquivo(){
        File file = new File("arquiv\\teste_estudo.txt");
        try{
            boolean criar = file.createNewFile();
            System.out.println("Arquivo criado: " + criar);
        } catch(IOException e) {
            e.printStackTrace();
        }

    }

}
