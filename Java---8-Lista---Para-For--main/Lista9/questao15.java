package nivel3;

import java.util.Scanner;

public class questao15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, cont = 0;
        for (int i = 1; i<= 8; i++){
            System.out.println("digite o " + i + "° numero: ");
            numero = sc.nextInt();
            if (numero > 50){
                cont++;

            }
        }
        sc.close();
        System.out.println("numeros < 50: " +cont);
    }
}
