package lista_do_while_;

import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int soma = 0;
        int cont = 0;
        double media;

        do {
            System.out.println("Digite seu numero");
            n = sm.nextInt();

            if (n >= 0) {
                soma += n;
                cont++;
            }

        } while (n >= 0);

        System.out.println("Programa encerrado");

        if (cont > 0) {
            media = (double) soma / cont;
            System.out.println("A sua media é " + media);
        } else {
            System.out.println("Nenhum valor válido foi digitado.");
        }

        sm.close();
    }
}