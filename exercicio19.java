package lista_do_while_;

import java.util.Scanner;

public class exercicio19 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int soma = 0;
        int cont = 0;
        do {
            System.out.println("Digite seu numero");
            n = sm.nextInt();
            if (n > 100){
                soma+= n;
                cont++;
            }
        }while (n > 0);
        System.out.println("Programa encerrado");
        System.out.println("A media dos numeros maiores que 100 são: " + soma/cont);
        sm.close();
    }
}
