import java.util.Scanner;

public class questao9 {

    public static double calcularMediaAluno(double nota1, double nota2, double nota3) {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    public static String determinarSituacao(double media) {
        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    public static double calcularMediaTurma(double[] medias) {
        double soma = 0;
        for (double m : medias) {
            soma += m;
        }
        return soma / medias.length;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantidade de alunos: ");
        int quantidadeAlunos = sc.nextInt();

        double[] medias = new double[quantidadeAlunos];

        for (int i = 0; i < quantidadeAlunos; i++) {
            System.out.print("Notas do aluno " + (i + 1) + " (3 notas): ");
            double nota1 = sc.nextDouble();
            double nota2 = sc.nextDouble();
            double nota3 = sc.nextDouble();

            double media = calcularMediaAluno(nota1, nota2, nota3);
            String situacao = determinarSituacao(media);
            medias[i] = media;

            System.out.println("Aluno " + (i + 1) + " - Média: " + media + " - " + situacao);
        }

        double mediaGeral = calcularMediaTurma(medias);
        System.out.println("Média geral da turma: " + mediaGeral);

        sc.close();
    }
}