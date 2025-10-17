public class Exercicio2 {
    public static void main(String[] args) {
        double preco = 5.0;
        double despesa = 200.0;
        int ingressos = 120;
        double maiorLucro = 0;
        double melhorPreco = 0;
        int melhorQtd = 0;

        System.out.println("Preço\tIngressos\tLucro");
        for (double p = preco; p >= 1.0; p -= 0.5) {
            int qtd = 120 + (int)((5.0 - p) / 0.5) * 26;
            double lucro = (p * qtd) - despesa;
            System.out.printf("R$ %.2f\t%d\t\tR$ %.2f%n", p, qtd, lucro);
            if (lucro > maiorLucro) {
                maiorLucro = lucro;
                melhorPreco = p;
                melhorQtd = qtd;
            }
        }

        System.out.println("\nLucro máximo: R$ " + String.format("%.2f", maiorLucro));
        System.out.println("Preço correspondente: R$ " + String.format("%.2f", melhorPreco));
        System.out.println("Quantidade de ingressos: " + melhorQtd);
    }
}
