package Lista9;

import java.util.Scanner;

public class questão3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.println("Digite um número ate (n): ");
        n = sc.nextInt();

        for (int i = 0; i <=n; i++) {
            System.out.println(i);
        }
    }
}
