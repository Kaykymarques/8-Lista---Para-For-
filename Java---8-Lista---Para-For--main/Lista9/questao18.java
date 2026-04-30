package nivel3;

import java.util.Scanner;

public class questao18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, cont = 0;

        System.out.println("Escreva um número e descubra se ele é primo: ");
        numero = sc.nextInt();

        for (int i = 1;i <= numero;i++){
            if (numero % i == 0){
                cont = cont+ 1;
            }
        }
        if (cont == 2){
            System.out.println("Número primo");
        }
        else {
            System.out.println("Não é número primo");
        }
        sc.close();
    }
}
