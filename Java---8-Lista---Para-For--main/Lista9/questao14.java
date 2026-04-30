package nivel3;

import java.util.Scanner;

public class questao14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int numero, postivo = 0;
        for (int i = 1; i<= 6; i++){
            System.out.println("digite o " + i + "° numero: ");
            numero = sc.nextInt();
            if (numero > 0){
                postivo += numero;
            }
        }
        sc.close();
        System.out.println("soma dos positivos: "+postivo);
    }
}
