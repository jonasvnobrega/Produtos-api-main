import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int codigo;
        char tipo;
        double valor, rendimento, totalInvestido = 0, totalJuros = 0;

        while (true) {
            System.out.print("Código do cliente (<=0 para encerrar): ");
            codigo = sc.nextInt();
            if (codigo <= 0) break;

            System.out.print("Tipo de investimento (P-Poupança, L-Plus, R-Renda Fixa): ");
            tipo = sc.next().toUpperCase().charAt(0);

            System.out.print("Valor investido: R$ ");
            valor = sc.nextDouble();

            switch (tipo) {
                case 'P': rendimento = valor * 0.015; break;
                case 'L': rendimento = valor * 0.02; break;
                case 'R': rendimento = valor * 0.04; break;
                default: 
                    System.out.println("Tipo inválido! Ignorado.\n");
                    continue;
            }

            System.out.printf("Rendimento mensal: R$ %.2f%n%n", rendimento);
            totalInvestido += valor;
            totalJuros += rendimento;
        }

        System.out.printf("Total investido: R$ %.2f%n", totalInvestido);
        System.out.printf("Total de juros pagos: R$ %.2f%n", totalJuros);

        sc.close();
    }
}
