package lista_do_while_;

import java.util.Scanner;

public class exercicio13 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int soma = 0;
        int cont  = 0;
        do {
            System.out.println("Digite seu numero");
            n = sm.nextInt();
            if (n > 0){
                cont++;
                soma+=n;

            }
        }while (n > 0);
        System.out.println("Programa encerrado");
        System.out.println("A soma total dos numeros digitados foram: " + soma);
        System.out.println("O total de NUMEROS digitados foram: " + cont);
        System.out.println("A media total foi: " + soma/cont);
        sm.close();
    }
}
