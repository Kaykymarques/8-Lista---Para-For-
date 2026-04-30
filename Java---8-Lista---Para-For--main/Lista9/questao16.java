package nivel3;

import java.util.Scanner;

public class questao16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = 0, b = 1, proximo;

        for (int i = 0; i < 10;i++){
            System.out.println( a+ " ");
            proximo = a + b;
            a = b;
            b = proximo;
        }
        sc.close();


    }
}
