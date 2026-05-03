package lista_do_while_;

import java.util.Scanner;

public class exercicio12 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int cont = 0;
        do {
            System.out.println("Digite um numero");
            n = sm.nextInt();
            if (n > 1){
                n = n/2;
                cont++;
            }
        }while (n > 1);
        System.out.println("Programa encerrado, o numero um, ou abaixo foi digitado");
        System.out.println("O numero de repetições necessarias foram: " + cont);
        sm.close();
    }
}
