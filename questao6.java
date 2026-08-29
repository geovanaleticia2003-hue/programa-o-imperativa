import java.util.Scanner;

public class questao6 {

    public static double calcularPotenciaHp(double massa, double altura, double tempo) {
        final double GRAVIDADE = 9.81;
        double potenciaWatts = (massa * GRAVIDADE * altura) / tempo;
        return potenciaWatts / 745.6999;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Massa: ");
        double massa = sc.nextDouble();
        System.out.print("Altura: ");
        double altura = sc.nextDouble();
        System.out.print("Tempo: ");
        double tempo = sc.nextDouble();

        double potenciaHp = calcularPotenciaHp(massa, altura, tempo);

        System.out.printf("Potência necessária: %.3f hp%n", potenciaHp);

        sc.close();
    }
}