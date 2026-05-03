package lista_do_while_;

import java.util.Scanner;

public class exercico2 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int cont = 0;
        do {
            System.out.println("Digite seu numero");
            n = sm.nextInt();
            if (n > 10){
                cont++;
            }

        }while (n > 0);
        System.out.println("Programa encerrado");
        System.out.println();
        System.out.println("O total de numeros maiores que 10 são: " + cont);

        sm.close();
    }
}
