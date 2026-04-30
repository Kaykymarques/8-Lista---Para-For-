package nivel3;

import java.util.Scanner;

public class questao11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, maior=-12345678;

        for (int i = 1; i<= 5; i++){
            System.out.println("digite o "+i+"° numero: ");
            numero = sc.nextInt();
            if (numero > maior){
                maior= numero;
            }
        }
        sc.close();
        System.out.println("maior: "+maior);
    }
}
