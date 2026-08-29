import java.util.Scanner;

public class questao8 {

    public static int calcularHoras(int totalSegundos) {
        return totalSegundos / 3600;
    }

    public static int calcularMinutos(int totalSegundos) {
        return (totalSegundos % 3600) / 60;
    }

    public static int calcularSegundosRestantes(int totalSegundos) {
        return totalSegundos % 60;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade total de segundos: ");
        int totalSegundos = sc.nextInt();

        int horas = calcularHoras(totalSegundos);
        int minutos = calcularMinutos(totalSegundos);
        int segundos = calcularSegundosRestantes(totalSegundos);

        System.out.println(horas + " hora(s)");
        System.out.println(minutos + " minuto(s)");
        System.out.println(segundos + " segundo(s)");

        sc.close();
    }
}