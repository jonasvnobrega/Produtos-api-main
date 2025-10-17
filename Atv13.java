import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soma1 = 0, soma2 = 0, soma3 = 0, soma4 = 0;
        int cont1 = 0, cont2 = 0, cont3 = 0, cont4 = 0;

        for (int i = 1; i <= 15; i++) {
            System.out.println("Pessoa " + i + ":");
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.print("Peso (kg): ");
            double peso = sc.nextDouble();
            System.out.println();

            if (idade >= 1 && idade <= 10) {
                soma1 += peso;
                cont1++;
            } else if (idade >= 11 && idade <= 20) {
                soma2 += peso;
                cont2++;
            } else if (idade >= 21 && idade <= 30) {
                soma3 += peso;
                cont3++;
            } else if (idade >= 31) {
                soma4 += peso;
                cont4++;
            }
        }

        System.out.printf("Média de peso (1-10 anos): %.2f kg%n", cont1 > 0 ? soma1 / cont1 : 0);
        System.out.printf("Média de peso (11-20 anos): %.2f kg%n", cont2 > 0 ? soma2 / cont2 : 0);
        System.out.printf("Média de peso (21-30 anos): %.2f kg%n", cont3 > 0 ? soma3 / cont3 : 0);
        System.out.printf("Média de peso (acima de 31 anos): %.2f kg%n", cont4 > 0 ? soma4 / cont4 : 0);

        sc.close();
    }
}
