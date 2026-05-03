package lista_do_while_;

import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        double n;
        double apli = 0;
         int cont = 0;
        do {
            System.out.println("Digite o valor inicial");
            n = sm.nextInt();
            if (n < 1000){
                apli = n / 0.05;
                cont++;
            }
        }while (apli < 1000);
        System.out.println("Programa encerrado");
        System.out.println("O numero de repetições necessarias foram: " + cont);
        sm.close();
    }
}
