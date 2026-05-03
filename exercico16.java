package lista_do_while_;

import java.util.Scanner;

public class exercico16 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int cont = 0;
        do {
            System.out.println("Digite seu numero");
            n = sm.nextInt();
            if (n > 10 && n < 50 ){
                cont++;
            }

        }while (n > 0);
        System.out.println("Programa encerrado");
        System.out.println("A quantidade de numeros no intervalo é de: " + cont);
        sm.close();

    }
}