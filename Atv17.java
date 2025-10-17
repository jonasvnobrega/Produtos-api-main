import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int canal;
        int[] contCanais = new int[4]; // índices 0-3 para canais 4,5,7,12
        int total = 0;

        while (true) {
            System.out.print("Digite o canal (0 para finalizar): ");
            canal = sc.nextInt();
            if (canal == 0) break;

            switch (canal) {
                case 4: contCanais[0]++; total++; break;
                case 5: contCanais[1]++; total++; break;
                case 7: contCanais[2]++; total++; break;
                case 12: contCanais[3]++; total++; break;
                default: System.out.println("Canal inválido!");
            }
        }

        if (total > 0) {
            System.out.println("\nPorcentagem de audiência:");
            System.out.printf("Canal 4: %.2f%%%n", (contCanais[0] / (double) total) * 100);
            System.out.printf("Canal 5: %.2f%%%n", (contCanais[1] / (double) total) * 100);
            System.out.printf("Canal 7: %.2f%%%n", (contCanais[2] / (double) total) * 100);
            System.out.printf("Canal 12: %.2f%%%n", (contCanais[3] / (double) total) * 100);
        } else {
            System.out.println("Nenhum canal informado.");
        }

        sc.close();
    }
}
