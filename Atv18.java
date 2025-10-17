import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;
        char sexo;
        double salario;
        int cont = 0, contMulheres200 = 0;
        double somaSalario = 0;
        int maiorIdade = Integer.MIN_VALUE, menorIdade = Integer.MAX_VALUE;
        double menorSalario = Double.MAX_VALUE;
        int idadeMenorSalario = 0;
        char sexoMenorSalario = ' ';

        while (true) {
            System.out.print("Idade (negativa para sair): ");
            idade = sc.nextInt();
            if (idade < 0) break;
            System.out.print("Sexo (M/F): ");
            sexo = sc.next().toUpperCase().charAt(0);
            System.out.print("Salário: R$ ");
            salario = sc.nextDouble();
            System.out.println();

            cont++;
            somaSalario += salario;

            if (idade > maiorIdade) maiorIdade = idade;
            if (idade < menorIdade) menorIdade = idade;

            if (sexo == 'F' && salario <= 200) contMulheres200++;

            if (salario < menorSalario) {
                menorSalario = salario;
                idadeMenorSalario = idade;
                sexoMenorSalario = sexo;
            }
        }

        if (cont > 0) {
            double mediaSalario = somaSalario / cont;
            System.out.printf("Média dos salários: R$ %.2f%n", mediaSalario);
            System.out.println("Maior idade: " + maiorIdade);
            System.out.println("Menor idade: " + menorIdade);
            System.out.println("Mulheres com salário até R$200: " + contMulheres200);
            System.out.printf("Pessoa com menor salário -> Idade: %d, Sexo: %c, Salário: R$ %.2f%n",
                    idadeMenorSalario, sexoMenorSalario, menorSalario);
        } else {
            System.out.println("Nenhum dado informado.");
        }

        sc.close();
    }
}
