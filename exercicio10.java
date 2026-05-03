package lista_do_while_;

import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int somap = 0;
        int somai = 0;
        do {
            System.out.println("Digite seu numero");
            n = sm.nextInt();
            if (n%2 == 0){
                somap+=n;

            }else {
                somai+=n;
            }
        }while (n > 0);
        System.out.println("Programa encerrado");
        System.out.println("A soma dos numeros pares são: " + somap);
        System.out.println("A soma dos numeros impares são: " + somai);
        sm.close();
    }
}
