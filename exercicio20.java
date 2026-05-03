package lista_do_while_;

import java.util.Scanner;

public class exercicio20 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        double n;
        double desc = 0;
        do {
            System.out.println("Digite o valor do produto");
            n = sm.nextInt();
            if (n > 500){
                desc = n*0.1;

            }
            if (n > 0){
                System.out.println("O valor total da compra foi de: " + n + "R$");
                System.out.println("O desconto aplicado foi de: " + desc + "Reais");
                System.out.println("O valor final foi de: " + (n - desc) );


            }
        }while (n > 0);
        System.out.println("Programa encerrado");
        sm.close();



    }
}
