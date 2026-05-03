package lista_do_while_;

import java.util.Scanner;

public class exercicio15 {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
       int x;
        do {
            System.out.println("Digite sua senha");
            x = sm.nextInt();
          if (x != 1234){
              System.out.println("Digite novamente");
              x = sm.nextInt();
          }

        }while (x != 1234);
        System.out.println("Programa encerrado");
        sm.close();


    }
}
