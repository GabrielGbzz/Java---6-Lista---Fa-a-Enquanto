package lista_do_while_;

import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n ;
        int soma = 0;
        do {
            System.out.println("Digite seu numero");
            n = sm.nextInt();
            if (n%3 == 0 && n > 0){
                soma += n;


            }

        }while (n > 0);
        System.out.println("Programa encerrado");
        System.out.println("A soma é: "  + soma);
        sm.close();
    }
}
