/**Crie um programa que use while para imprimir os números pares de 2 até 20.
 *
 *
 */





package org.example;

public class exercicio8 {

    public static void main(String[] args) {
        int i = 2; // Início do contador

        while (i <= 20) {
            System.out.println(i); // Imprime o número atual
            i += 2; // Incrementa de 2 em 2 para pegar apenas os pares
        }
    }
}

