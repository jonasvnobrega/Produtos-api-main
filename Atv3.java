import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] idades = new int[8];
        int faixa1 = 0, faixa2 = 0, faixa3 = 0, faixa4 = 0, faixa5 = 0;

        for (int i = 0; i < 8; i++) {
            System.out.print("Idade da pessoa " + (i + 1) + ": ");
            idades[i] = sc.nextInt();
            if (idades[i] <= 15) faixa1++;
            else if (idades[i] <= 30) faixa2++;
            else if (idades[i] <= 45) faixa3++;
            else if (idades[i] <= 60) faixa4++;
            else faixa5++;
        }

        System.out.println("\nQuantidade em cada faixa etária:");
        System.out.println("Até 15 anos: " + faixa1);
        System.out.println("De 16 a 30 anos: " + faixa2);
        System.out.println("De 31 a 45 anos: " + faixa3);
        System.out.println("De 46 a 60 anos: " + faixa4);
        System.out.println("Acima de 60 anos: " + faixa5);

        double pFaixa1 = (faixa1 / 8.0) * 100;
        double pFaixa5 = (faixa5 / 8.0) * 100;

        System.out.printf("%nPorcentagem até 15 anos: %.2f%%%n", pFaixa1);
        System.out.printf("Porcentagem acima de 60 anos: %.2f%%%n", pFaixa5);

        sc.close();
    }
}
