import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalPessoas = 10;
        double somaIdades = 0;
        int contPesoAltura = 0;
        int contAltos = 0;
        int contAltosFaixaIdade = 0;

        for (int i = 1; i <= totalPessoas; i++) {
            System.out.println("Pessoa " + i + ":");
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.print("Peso (kg): ");
            double peso = sc.nextDouble();
            System.out.print("Altura (m): ");
            double altura = sc.nextDouble();
            System.out.println();

            somaIdades += idade;

            if (peso > 90 && altura < 1.5) contPesoAltura++;
            if (altura > 1.9) {
                contAltos++;
                if (idade >= 10 && idade <= 30) contAltosFaixaIdade++;
            }
        }

        double mediaIdade = somaIdades / totalPessoas;
        double porcentagemFaixa = contAltos > 0 ? (contAltosFaixaIdade / (double) contAltos) * 100 : 0;

        System.out.printf("Média das idades: %.2f%n", mediaIdade);
        System.out.println("Quantidade com peso > 90 kg e altura < 1,50 m: " + contPesoAltura);
        System.out.printf("Porcentagem com idade entre 10 e 30 anos entre os que medem > 1,90 m: %.2f%%%n", porcentagemFaixa);

        sc.close();
    }
}
