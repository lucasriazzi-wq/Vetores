
import java.util.Scanner;

public class Questao1 {

    public static void main(String[] args) throws Exception {

        System.out.println("\nGerenciamento de sensores de temperatura em um laboratório\n");

        double sensores[] = new double[5];
        double temperatura;
        double soma = 0;

        Scanner input = new Scanner(System.in);

        for (int c = 0; c < 5; c++) {
            System.out.print("Digite a temperatura do sensor " + (c + 1) + ": ");
            temperatura = input.nextDouble();
            sensores[c] = temperatura;
            soma = soma + sensores[c];

        }
        double media = soma / 5;
        System.out.println("\nA média de temperatura dos sensores é: " + media + " graus\n");
        input.close();

    }
}
