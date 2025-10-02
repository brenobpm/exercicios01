/**
 * Declare uma variável do tipo double com valor 9.78. Converta-a para int (casting) e exiba o valor convertido, por exemplo:
 */


package org.example;

public class exercicio04 {

    public static void main(String[] args) {

        double original = 9.78d;
        int convertido = (int) original; // Down casting

        System. out. println("Valor original:" + original);
        System. out. println("Valor convertido para inteiro:" + convertido);

    }
}
