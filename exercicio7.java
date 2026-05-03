package lista_do_while_;

import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int soma = 0;
        int cont = 0;
        do {
            System.out.println("Digite seus numeros");
            n = sm.nextInt();
            if (n>50) {
                soma += n;
                
            }
            cont++;


        }while (cont < 8);
        System.out.println("Programa encerrado");
        System.out.println("A soma é " + soma);
        sm.close();
    }
}
