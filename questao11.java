import java.util.Scanner;

public class questao11 {

    public static int maiorNumero(int[] numeros) {
        int maior = numeros[0];
        for (int n : numeros) {
            if (n > maior) {
                maior = n;
            }
        }
        return maior;
    }

    public static int menorNumero(int[] numeros) {
        int menor = numeros[0];
        for (int n : numeros) {
            if (n < menor) {
                menor = n;
            }
        }
        return menor;
    }

    public static int quantidadePares(int[] numeros) {
        int quantidade = 0;
        for (int n : numeros) {
            if (n % 2 == 0) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public static double calcularMedia(int[] numeros) {
        int soma = 0;
        for (int n : numeros) {
            soma += n;
        }
        return (double) soma / numeros.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int TOTAL_NUMEROS = 10;
        int[] numeros = new int[TOTAL_NUMEROS];

        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < TOTAL_NUMEROS; i++) {
            numeros[i] = sc.nextInt();
        }

        int maior = maiorNumero(numeros);
        int menor = menorNumero(numeros);
        int pares = quantidadePares(numeros);
        double media = calcularMedia(numeros);

        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);
        System.out.println("Quantidade de pares: " + pares);
        System.out.println("Média: " + media);

        sc.close();
    }
}