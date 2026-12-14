package br.com.moraessite.maratonajava.javacore.Oexception.exception.test;

import br.com.moraessite.maratonajava.javacore.Oexception.exception.dominio.Leitor1;
import br.com.moraessite.maratonajava.javacore.Oexception.exception.dominio.Leitor2;

import java.io.*;

public class TryWithResourcesTest01 {
    static void main() {
        lerArquivo();
    }

    public static void lerArquivo() {
        try(Leitor1 leitor1= new Leitor1();
            Leitor2 leitor2= new Leitor2();){

        } catch (IOException e){

        }
    }

    public static void lerArquivoBasic() {
        try(Reader reader = new BufferedReader(new FileReader("teste.txt"))){

        } catch (IOException e){

        }
    }

    public static void lerArquivoBasic2(){
        Reader reader =  null;
        try {
            reader = new BufferedReader(new FileReader("teste.txt"));
        } catch (FileNotFoundException e) {

        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
