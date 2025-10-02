/**Crie um método estático chamado multiplicaPorDois que receba um inteiro e retorne esse número multiplicado por 2. No método main, chame multiplicaPorDois(5) e exiba o resultado:

 5 multiplicado por 2 é 10
 *
 *
 *
 */

package org.example;

public class exercicio11 {

    // Método estático que recebe um inteiro e retorna o valor multiplicado por 2
    public static int multiplicaPorDois(int numero) {
        return numero * 2;
    }

    public static void main(String[] args) {
        int resultado = multiplicaPorDois(5);
        System.out.println("5 multiplicado por 2 é " + resultado);
    }
}

