import java.util.Arrays;
import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 5; i++) {
            int[] valores = new int[4];
            System.out.println("Grupo " + i + ":");
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o valor " + (j + 1) + ": ");
                valores[j] = sc.nextInt();
            }
            System.out.println("Ordem lida: " + Arrays.toString(valores));
            int[] crescente = valores.clone();
            Arrays.sort(crescente);
            System.out.println("Ordem crescente: " + Arrays.toString(crescente));
            int[] decrescente = crescente.clone();
            for (int k = 0; k < decrescente.length / 2; k++) {
                int temp = decrescente[k];
                decrescente[k] = decrescente[decrescente.length - 1 - k];
                decrescente[decrescente.length - 1 - k] = temp;
            }
            System.out.println("Ordem decrescente: " + Arrays.toString(decrescente));
            System.out.println();
        }
        sc.close();
    }
}
