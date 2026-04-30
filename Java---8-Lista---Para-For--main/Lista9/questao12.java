package nivel3;

import java.util.Scanner;

public class questao12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, menor= 12345678;

        for (int i = 1; i<= 5; i++) {
            System.out.println("digite o " + i + "° numero: ");
            numero = sc.nextInt();
            if (numero < menor) {
                menor = numero;
            }
        }
        sc.close();
        System.out.println("menor: "+menor);
    }
}
