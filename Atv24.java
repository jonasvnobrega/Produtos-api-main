import java.util.Scanner;

public class Exercicio24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int valor;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        while (true) {
            System.out.print("Digite um valor inteiro positivo (0 para encerrar): ");
            valor = sc.nextInt();
            if (valor == 0) break;
            if (valor < 0) continue;

            if (valor > maior) maior = valor;
            if (valor < menor) menor = valor;
        }

        if (maior != Integer.MIN_VALUE && menor != Integer.MAX_VALUE) {
            System.out.println("Maior valor: " + maior);
            System.out.println("Menor valor: " + menor);
        } else {
            System.out.println("Nenhum valor válido informado.");
        }

        sc.close();
    }
}
