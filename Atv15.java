import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contSim = 0, contNao = 0;
        int contMulheresSim = 0;
        int totalHomens = 0, contHomensNao = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i + ":");
            System.out.print("Sexo (M/F): ");
            char sexo = sc.next().toUpperCase().charAt(0);
            System.out.print("Resposta (S/N): ");
            char resposta = sc.next().toUpperCase().charAt(0);
            System.out.println();

            if (resposta == 'S') contSim++;
            else if (resposta == 'N') contNao++;

            if (sexo == 'F' && resposta == 'S') contMulheresSim++;
            if (sexo == 'M') {
                totalHomens++;
                if (resposta == 'N') contHomensNao++;
            }
        }

        double porcentagemHomensNao = totalHomens > 0 ? (contHomensNao / (double) totalHomens) * 100 : 0;

        System.out.println("Número de pessoas que responderam 'sim': " + contSim);
        System.out.println("Número de pessoas que responderam 'não': " + contNao);
        System.out.println("Número de mulheres que responderam 'sim': " + contMulheresSim);
        System.out.printf("Porcentagem de homens que responderam 'não': %.2f%%%n", porcentagemHomensNao);

        sc.close();
    }
}
