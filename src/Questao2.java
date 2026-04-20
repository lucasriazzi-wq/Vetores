
import java.util.Scanner;

public class Questao2 {

    public static void main(String[] args) {

        System.out.println("\nSistema de análise de desempenho atlético\n");

        double[] voltas = new double[8];
        double soma = 0;
        double media;

        Scanner input = new Scanner(System.in);

        for (int c = 0; c < 8; c++) {
            System.out.print("Digite o tempo da volta " + (c + 1) + ": ");
            voltas[c] = input.nextDouble();
            soma = soma + voltas[c];

            if (voltas[c] < 60) {
                System.out.println("Bônus de Performance Alcançado na volta " + (c + 1));
            }
        }

        media = soma / 8;

        double melhorTempo = voltas[0];
        double piorTempo = voltas[0];
        int abaixoMedia = 0;

        for (int c = 0; c < 8; c++) {

            if (voltas[c] < melhorTempo) {
                melhorTempo = voltas[c];
            }

            if (voltas[c] > piorTempo) {
                piorTempo = voltas[c];
            }

            if (voltas[c] < media) {
                abaixoMedia++;
            }
        }

        System.out.println("\nMelhor tempo: " + melhorTempo);
        System.out.println("Pior tempo: " + piorTempo);
        System.out.println("Voltas abaixo da média: " + abaixoMedia);

        input.close();
    }
}
