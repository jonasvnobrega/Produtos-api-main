import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contOtimo = 0, contBom = 0, contRegular = 0;
        int somaIdadeOtimo = 0;

        for (int i = 1; i <= 15; i++) {
            System.out.println("Espectador " + i + ":");
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.print("Opinião (3-ótimo, 2-bom, 1-regular): ");
            int opiniao = sc.nextInt();
            System.out.println();

            if (opiniao == 3) {
                contOtimo++;
                somaIdadeOtimo += idade;
            } else if (opiniao == 2) {
                contBom++;
            } else if (opiniao == 1) {
                contRegular++;
            }
        }

        double mediaIdadeOtimo = contOtimo > 0 ? (double) somaIdadeOtimo / contOtimo : 0;
        double porcentagemBom = (contBom / 15.0) * 100;

        System.out.printf("Média de idade dos que responderam 'ótimo': %.2f%n", mediaIdadeOtimo);
        System.out.println("Quantidade de pessoas que responderam 'regular': " + contRegular);
        System.out.printf("Porcentagem de pessoas que responderam 'bom': %.2f%%%n", porcentagemBom);

        sc.close();
    }
}
