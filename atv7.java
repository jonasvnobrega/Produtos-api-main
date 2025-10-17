import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contMais50 = 0, contAltura = 0, contPesoMenor40 = 0;
        double somaAltura = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.println("Pessoa " + i + ":");
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.print("Altura (em metros): ");
            double altura = sc.nextDouble();
            System.out.print("Peso (em kg): ");
            double peso = sc.nextDouble();
            System.out.println();

            if (idade > 50) contMais50++;
            if (idade >= 10 && idade <= 20) {
                somaAltura += altura;
                contAltura++;
            }
            if (peso < 40) contPesoMenor40++;
        }

        double mediaAltura = contAltura > 0 ? somaAltura / contAltura : 0;
        double porcentagemPeso = (contPesoMenor40 / 5.0) * 100;

        System.out.println("Quantidade de pessoas com mais de 50 anos: " + contMais50);
        System.out.printf("Média das alturas (10 a 20 anos): %.2f m%n", mediaAltura);
        System.out.printf("Porcentagem com peso < 40 kg: %.2f%%%n", porcentagemPeso);

        sc.close();
    }
}
