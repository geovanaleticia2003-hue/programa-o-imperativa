import java.util.Scanner;

public class questao4 {

    public static int calcularQuantidadeAzulejos(double alturaParede, double larguraParede,
                                                   double alturaAzulejo, double larguraAzulejo) {
        double areaParede = alturaParede * larguraParede;
        double areaAzulejo = alturaAzulejo * larguraAzulejo;
        double quantidade = areaParede / areaAzulejo;
        return (int) Math.ceil(quantidade);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Altura da parede: ");
        double alturaParede = sc.nextDouble();
        System.out.print("Largura da parede: ");
        double larguraParede = sc.nextDouble();
        System.out.print("Altura do azulejo: ");
        double alturaAzulejo = sc.nextDouble();
        System.out.print("Largura do azulejo: ");
        double larguraAzulejo = sc.nextDouble();

        int quantidade = calcularQuantidadeAzulejos(alturaParede, larguraParede, alturaAzulejo, larguraAzulejo);

        System.out.println("Quantidade de azulejos necessários: " + quantidade);

        sc.close();
    }
}