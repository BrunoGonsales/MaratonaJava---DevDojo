package br.com.moraessite.maratonajava.javacore.Oexception.runtime.test;

public class RuntimeExceptionTest03 {
    static void main() {
        abreConexao();
    }

    private static void abreConexao(){
        try {
            System.out.println("Abrindo Arquivo");
            System.out.println("Escrevendo dados no arquivo");
        } catch (Exception e){
            e.printStackTrace();

        } finally {
            System.out.println("Fechando recurso libero pelo SO");
        }
    }

    private static void abreConexao2(){
        try {
            System.out.println("Abrindo Arquivo");
            System.out.println("Escrevendo dados no arquivo");
        }finally {
            System.out.println("Fechando recurso libero pelo SO");
        }

    }
}
