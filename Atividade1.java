import java.util.Scanner;

public class SistemaEscolar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[8]; // 8 notas anuais (2 por bimestre)
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];
        double mediaFinal;

        // Recebendo as 8 notas do aluno
        System.out.println("=== Sistema Escolar - Entrada de Notas ===");
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Calculando as médias bimestrais
        for (int i = 0; i < 4; i++) {
            int idx = i * 2;
            mediasBimestrais[i] = (notas[idx] + notas[idx + 1]) / 2;
        }

        // Calculando as médias semestrais
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Calculando a média final
        mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Apresentando os resultados
        System.out.println("\n=== Resultados ===");

        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº Bimestre: %.2f\n", (i + 1), mediasBimestrais[i]);
        }

        for (int i = 0; i < 2; i++) {
            System.out.printf("Média do %dº Semestre: %.2f\n", (i + 1), mediasSemestrais[i]);
        }

        System.out.printf("Média Final Anual: %.2f\n", mediaFinal);

        scanner.close();
    }
}
