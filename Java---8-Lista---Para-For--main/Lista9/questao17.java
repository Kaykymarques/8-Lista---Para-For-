package nivel3;

import java.util.Scanner;

public class questao17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.println("Escreva um número e descubra seus divisíveis: ");
        numero = sc.nextInt();

        for (int i = 1;i <= numero;i++){
            if (numero % i == 0){
                System.out.println(i);
            }
        }
        sc.close();
    }
}
