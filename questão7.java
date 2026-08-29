import java.util.Scanner;

public class questao7 {

    public static long calcularFatorial(int numero) {
        long resultado = 1;
        for (int i = 2; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro não negativo: ");
        int numero = sc.nextInt();

        long fatorial = calcularFatorial(numero);

        System.out.println("Fatorial: " + fatorial);

        sc.close();
    }
}