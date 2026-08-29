import java.util.ArrayList;
import java.util.Scanner;

public class questao12 {

    public static int calcularQuantidade(ArrayList<Integer> numeros) {
        return numeros.size();
    }

    public static int calcularSoma(ArrayList<Integer> numeros) {
        int soma = 0;
        for (int n : numeros) {
            soma += n;
        }
        return soma;
    }

    public static double calcularMedia(ArrayList<Integer> numeros) {
        return (double) calcularSoma(numeros) / calcularQuantidade(numeros);
    }

    public static int calcularMaior(ArrayList<Integer> numeros) {
        int maior = numeros.get(0);
        for (int n : numeros) {
            if (n > maior) {
                maior = n;
            }
        }
        return maior;
    }

    public static int calcularMenor(ArrayList<Integer> numeros) {
        int menor = numeros.get(0);
        for (int n : numeros) {
            if (n < menor) {
                menor = n;
            }
        }
        return menor;
    }

    public static int calcularQuantidadePares(ArrayList<Integer> numeros) {
        int quantidade = 0;
        for (int n : numeros) {
            if (n % 2 == 0) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public static int calcularQuantidadeImpares(ArrayList<Integer> numeros) {
        int quantidade = 0;
        for (int n : numeros) {
            if (n % 2 != 0) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        System.out.println("Digite números inteiros positivos (-1 para encerrar):");
        int numero = sc.nextInt();
        while (numero != -1) {
            numeros.add(numero);
            numero = sc.nextInt();
        }

        int quantidade = calcularQuantidade(numeros);
        int soma = calcularSoma(numeros);
        double media = calcularMedia(numeros);
        int maior = calcularMaior(numeros);
        int menor = calcularMenor(numeros);
        int pares = calcularQuantidadePares(numeros);
        int impares = calcularQuantidadeImpares(numeros);

        System.out.println("Quantidade de números: " + quantidade);
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);
        System.out.println("Maior número: " + maior);
        System.out.println("Menor número: " + menor);
        System.out.println("Quantidade de pares: " + pares);
        System.out.println("Quantidade de ímpares: " + impares);

        sc.close();
    }
}