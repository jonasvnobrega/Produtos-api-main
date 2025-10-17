import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char tipo;
        double compra, venda;
        int contLucroMaior1000 = 0, contLucroMenor200 = 0;
        double lucroTotal = 0;

        while (true) {
            System.out.print("Tipo da ação (F para finalizar): ");
            tipo = sc.next().toUpperCase().charAt(0);
            if (tipo == 'F') break;

            System.out.print("Preço de compra: R$ ");
            compra = sc.nextDouble();
            System.out.print("Preço de venda: R$ ");
            venda = sc.nextDouble();

            double lucro = venda - compra;
            System.out.printf("Lucro da ação %c: R$ %.2f%n", tipo, lucro);

            lucroTotal += lucro;
            if (lucro > 1000) contLucroMaior1000++;
            if (lucro < 200) contLucroMenor200++;

            System.out.println();
        }

        System.out.println("\nResumo:");
        System.out.println("Ações com lucro > R$1000: " + contLucroMaior1000);
        System.out.println("Ações com lucro < R$200: " + contLucroMenor200);
        System.out.printf("Lucro total: R$ %.2f%n", lucroTotal);

        sc.close();
    }
}
