package Lista9;

import java.util.Scanner;

public class questão9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int fatorial, mul = 1;

        System.out.println("Digite o número e descubra seu fatorial: ");
        fatorial = sc.nextInt();

        for (int i = 1 ;i <= fatorial; i++){
            mul = mul * i;
        }
        sc.close();

        System.out.println("Fatorial: "+mul);
    }
}
