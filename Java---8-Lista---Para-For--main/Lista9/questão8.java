package Lista9;

import java.util.Scanner;

public class questão8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int tabuada;

        System.out.println("Digite qual tabuada você deseja saber: ");
        tabuada = sc.nextInt();

        for (int i = 0 ;i <= 10; i++){
            System.out.println(tabuada+" * "+i+" = "+i*tabuada);
        }
    }
}
