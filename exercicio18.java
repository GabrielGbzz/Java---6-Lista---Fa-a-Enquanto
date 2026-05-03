package lista_do_while_;

import java.util.Scanner;

public class exercicio18 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int n;
        int cont = 0;
        int contM = 0;
        int contm = 0;
        do {
            System.out.println("Digite seu numero");
            n = sm.nextInt();
            if (n > 50){
                contM++;

            }else if (n < 20){
                contm++;
            }
            cont++;
        }while (cont < 10);
        System.out.println("Programa encerrado");
        System.out.println("Os numeros maiores que 50 são: " + contM);
        System.out.println("Os numeros menores que 20 são:" + contm);
        sm.close();
    }
}
