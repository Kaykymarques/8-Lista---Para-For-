package nivel3;

import java.util.Scanner;

public class questao20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double nota;
        int aprovado = 0, reprovado = 0;

        for (int i = 1; i <= 10; i++) {

            System.out.println("Digite a nota do " + i + "° aluno: ");
            System.out.println("Nota de 0 a 10");
            nota = sc.nextDouble();

           while (nota < 0 || nota > 10){
               System.out.println("Digite novamente a nota do "+i+"° aluno:");
               nota = sc.nextDouble();
           }
            if (nota >= 7) {
                aprovado = aprovado + 1;
            } else {
                reprovado = reprovado + 1;
            }

        }

        System.out.println("Aprovado: "+aprovado);
        System.out.println("Reprovado: "+reprovado);
    }
}
