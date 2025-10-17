import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
        double salario;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Novo salário");
            System.out.println("2. Férias");
            System.out.println("3. Décimo terceiro");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o salário atual: R$ ");
                    salario = sc.nextDouble();
                    double reajuste;
                    if (salario <= 1000) reajuste = 0.20;
                    else if (salario <= 2000) reajuste = 0.15;
                    else if (salario <= 3000) reajuste = 0.10;
                    else reajuste = 0.05;
                    double novoSalario = salario * (1 + reajuste);
                    System.out.printf("Novo salário: R$ %.2f%n", novoSalario);
                    break;
                case 2:
                    System.out.print("Digite o salário atual: R$ ");
                    salario = sc.nextDouble();
                    double ferias = salario + salario / 3;
                    System.out.printf("Salário de férias: R$ %.2f%n", ferias);
                    break;
                case 3:
                    System.out.print("Digite o salário atual: R$ ");
                    salario = sc.nextDouble();
                    System.out.print("Meses trabalhados (1-12): ");
                    int meses = sc.nextInt();
                    double decimo = (salario / 12) * meses;
                    System.out.printf("Décimo terceiro proporcional: R$ %.2f%n", decimo);
                    break;
                case 4:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 4);

        sc.close();
    }
}
