package nivel3;

import java.util.Scanner;

public class questao13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int numero, pares = 0;

        for (int i = 1; i<= 10; i++) {
            System.out.println("digite o " + i + "° numero: ");
            numero = sc.nextInt();
            if (numero % 2 == 0){
                pares++;
            }
        }
        sc.close();
        System.out.println("pares: "+pares);
    }
}
