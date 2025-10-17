import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contIdadePeso = 0;
        int contAltura = 0;
        double somaIdadeAltura = 0;
        int contOlhosAzuis = 0;
        int contRuivosSemOlhosAzuis = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.println("Pessoa " + i + ":");
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.print("Peso (kg): ");
            double peso = sc.nextDouble();
            System.out.print("Altura (m): ");
            double altura = sc.nextDouble();
            System.out.print("Cor dos olhos (A-azuis, P-pretos, V-verdes, C-castanhos): ");
            char olhos = sc.next().toUpperCase().charAt(0);
            System.out.print("Cor dos cabelos (P-pretos, C-castanhos, L-louros, R-ruivos): ");
            char cabelos = sc.next().toUpperCase().charAt(0);
            System.out.println();

            if (idade > 50 && peso < 60) contIdadePeso++;
            if (altura < 1.5) {
                somaIdadeAltura += idade;
                contAltura++;
            }
            if (olhos == 'A') contOlhosAzuis++;
            if (cabelos == 'R' && olhos != 'A') contRuivosSemOlhosAzuis++;
        }

        double mediaIdadeAltura = contAltura > 0 ? somaIdadeAltura / contAltura : 0;
        double porcentagemOlhosAzuis = (contOlhosAzuis / 6.0) * 100;

        System.out.println("Quantidade de pessoas com idade > 50 e peso < 60 kg: " + contIdadePeso);
        System.out.printf("Média das idades das pessoas com altura < 1,50 m: %.2f%n", mediaIdadeAltura);
        System.out.printf("Porcentagem de pessoas com olhos azuis: %.2f%%%n", porcentagemOlhosAzuis);
        System.out.println("Quantidade de pessoas ruivas sem olhos azuis: " + contRuivosSemOlhosAzuis);

        sc.close();
    }
}
