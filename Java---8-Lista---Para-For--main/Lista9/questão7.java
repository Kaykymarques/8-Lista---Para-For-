package Lista9;

import java.util.Scanner;

public class questão7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, soma = 0;
        System.out.println("Digite um número e saiba a soma dos números até ele: ");
        n = sc.nextInt();

        for (int i = 0; i <= n; i++){
            soma = soma + i;
        }
        sc.close();

        System.out.println(soma);
    }
}
