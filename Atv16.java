import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idade, soma = 0, cont = 0;

        while (true) {
            System.out.print("Digite a idade (0 para finalizar): ");
            idade = sc.nextInt();
            if (idade == 0) break;
            soma += idade;
            cont++;
        }

        if (cont > 0) {
            double media = (double) soma / cont;
            System.out.printf("Média das idades: %.2f%n", media);
        } else {
            System.out.println("Nenhuma idade informada.");
        }

        sc.close();
    }
}
