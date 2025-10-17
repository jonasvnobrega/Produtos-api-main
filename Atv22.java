import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;
        double altura, somaAltura = 0;
        int cont = 0;

        while (true) {
            System.out.print("Digite a idade (<=0 para encerrar): ");
            idade = sc.nextInt();
            if (idade <= 0) break;

            System.out.print("Digite a altura (m): ");
            altura = sc.nextDouble();

            if (idade > 50) {
                somaAltura += altura;
                cont++;
            }
        }

        if (cont > 0) {
            double media = somaAltura / cont;
            System.out.printf("Média das alturas (idade > 50): %.2f m%n", media);
        } else {
            System.out.println("Nenhuma pessoa com idade > 50 foi informada.");
        }

        sc.close();
    }
}
