import java.util.Scanner;

public class questao3 {

    public static double calcularMedia(double[] salarios) {
        double soma = 0;
        for (double s : salarios) {
            soma += s;
        }
        return soma / salarios.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantidade de funcionários: ");
        int quantidade = sc.nextInt();

        double[] salarios = new double[quantidade];
        for (int i = 0; i < quantidade; i++) {
            System.out.print("Salário do funcionário " + (i + 1) + ": ");
            salarios[i] = sc.nextDouble();
        }

        double media = calcularMedia(salarios);

        System.out.printf("Média salarial: %.2f%n", media);

        sc.close();
    }
}