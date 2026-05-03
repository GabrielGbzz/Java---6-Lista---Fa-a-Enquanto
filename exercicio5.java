package lista_do_while_;

import java.util.Scanner;

public class exercicio5 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;

        do {

            System.out.println("Digite seu numero");
            n = sm.nextInt();
            int dob = n * 2;
           if (n > 0) {
               System.out.println("O dobro dele é: " + dob);

           }

        }while (n > 0);
        System.out.println("Programa encerrado");
        sm.close();

    }
}