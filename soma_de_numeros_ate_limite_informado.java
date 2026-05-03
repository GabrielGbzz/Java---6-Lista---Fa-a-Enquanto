package lista_do_while_;

import java.util.Scanner;

public class soma_de_numeros_ate_limite_informado {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int soma = 0;
        int lim;
         System.out.println("Digite um numero limite");
        lim = sm.nextInt();
        do {

                System.out.println("Digite mais um numero!");
               n =  sm.nextInt();
               soma+= n;

        }while (soma < lim);
        System.out.println("Programa encerrado");
        System.out.println("a soma foi: " + soma + " O limite foi: " + lim);
        sm.close();

    }
}
