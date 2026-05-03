package lista_do_while_;

import java.util.Scanner;

public class exercicio14 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        do {
            System.out.println("Digite");
            n = sm.nextInt();
            if ( n > 0 && n < 10){
                System.out.println("A nota digita foi " + n);

            }
        }while (n != 0);
        System.out.println("Programa encerrado");
        System.out.println("A nota digita foi " + n);
        sm.close();
    }
}
