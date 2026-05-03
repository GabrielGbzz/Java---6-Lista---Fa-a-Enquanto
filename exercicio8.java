package lista_do_while_;

import java.util.Scanner;

public class exercicio8 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int cont = 0;
        do {
            System.out.println("Digite seu numero");
            n = sm.nextInt();
            if (n%5 == 0 && n > 0){
                cont++;
            }
        }while (n > 0);
        System.out.println("Programa encerrado");
        System.out.println("Os numeros multiplos de cinco são: " + cont);
        sm.close();

    }
}
