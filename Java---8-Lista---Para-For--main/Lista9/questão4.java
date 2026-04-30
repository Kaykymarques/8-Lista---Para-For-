package Lista9;

import java.util.Scanner;



public class questão4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("digite um número de o ate 100 de 5 em 5:");
        n = sc.nextInt();
        for (int i = 0; i <= 100; i += 5) {
            System.out.println(i);
        }
    }
}