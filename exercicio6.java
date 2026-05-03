package lista_do_while_;

import java.util.Scanner;

import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);

        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int n;

        do {
            System.out.println("Digite seu numero");
            n = sm.nextInt();

            if (n != 0) {
                if (n > maior) {
                    maior = n;
                }
                if (n < menor) {
                    menor = n;
                }
            }

        } while (n != 0);

        if (maior != Integer.MIN_VALUE) {
            System.out.println("O maior é " + maior);
            System.out.println("O menor é " + menor);
        } else {
            System.out.println("Nenhum numero valido foi digitado.");
        }

        sm.close();
    }
}