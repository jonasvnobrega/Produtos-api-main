import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int voto;
        int[] candidatos = new int[4]; // Códigos 1 a 4
        int nulos = 0;
        int brancos = 0;
        int totalVotos = 0;

        while (true) {
            System.out.print("Digite o voto (1-4 candidatos, 5 nulo, 6 branco, 0 para encerrar): ");
            voto = sc.nextInt();
            if (voto == 0) break;

            switch (voto) {
                case 1: candidatos[0]++; totalVotos++; break;
                case 2: candidatos[1]++; totalVotos++; break;
                case 3: candidatos[2]++; totalVotos++; break;
                case 4: candidatos[3]++; totalVotos++; break;
                case 5: nulos++; totalVotos++; break;
                case 6: brancos++; totalVotos++; break;
                default: System.out.println("Voto inválido!"); 
            }
        }

        System.out.println("\nResultado da votação:");
        for (int i = 0; i < 4; i++) {
            System.out.println("Candidato " + (i+1) + ": " + candidatos[i] + " votos");
        }
        System.out.println("Votos nulos: " + nulos);
        System.out.println("Votos brancos: " + brancos);

        if (totalVotos > 0) {
            System.out.printf("Porcentagem de votos nulos: %.2f%%%n", (nulos/(double)totalVotos)*100);
            System.out.printf("Porcentagem de votos brancos: %.2f%%%n", (brancos/(double)totalVotos)*100);
        }

        sc.close();
    }
}
