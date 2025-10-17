import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor do carro: R$ ");
        double valor = sc.nextDouble();

        double valorAVista = valor * 0.8;
        System.out.printf("\nCompra à vista: R$ %.2f%n%n", valorAVista);

        int[] parcelas = {6, 12, 18, 24, 30, 36, 42, 48, 54, 60};
        double[] acrescimos = {0.03, 0.06, 0.09, 0.12, 0.15, 0.18, 0.21, 0.24, 0.27, 0.30};

        System.out.println("Parcelas\tPreço final\tValor da parcela");
        for (int i = 0; i < parcelas.length; i++) {
            double precoFinal = valor * (1 + acrescimos[i]);
            double valorParcela = precoFinal / parcelas[i];
            System.out.printf("%d\t\tR$ %.2f\t\tR$ %.2f%n", parcelas[i], precoFinal, valorParcela);
        }

        sc.close();
    }
}
