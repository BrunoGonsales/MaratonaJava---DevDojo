package br.com.moraessite.maratonajava.estudando.Oexcecoes.exception.test;

import br.com.moraessite.maratonajava.estudando.Oexcecoes.exception.dominio.Leitor1;
import br.com.moraessite.maratonajava.estudando.Oexcecoes.exception.dominio.Leitor2;

import java.io.*;

public class TryWithResourcesTest01 {

    static void main() {
        lerArquivo();
    }

    public static void lerArquivo(){
        try (Leitor1 leitor1 = new Leitor1();
             Leitor2 leitor2 = new Leitor2()){

        } catch (IOException e) {

        }
    }

    // Forma antiga
    public static void LerArquivo2() {
        Reader reader = null;
        try {
            reader = new BufferedReader(new FileReader("teste.txt"));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

    }
}
