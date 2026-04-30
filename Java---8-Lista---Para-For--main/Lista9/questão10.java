package Lista9;

import java.util.Scanner;

public class questão10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double media, numero, soma = 0;

        for (int i = 1 ;i <= 5; i++){
            System.out.println("Digite "+i+"° número: ");
            numero = sc.nextInt();
            soma = soma + numero;
        }
        sc.close();

        media = soma / 5;
        System.out.println("Média dos 5 números: "+media);
    }
}
