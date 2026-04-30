package Lista9;

import java.util.Scanner;

public class questão5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Insira números de 0 ate 20:");
        n = sc.nextInt();
        for (int i = 0; i <= 20; i += 2) {
            System.out.println(i);
        }
    }
}