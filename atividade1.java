import java.util.Scanner;

public class SistemaEscolar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double[] notas = new double[8];
        
        // Recebendo as 8 notas anuais
        System.out.println("Digite as 8 notas anuais do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Nota %d: ", i + 1);
            notas[i] = scanner.nextDouble();
        }
        
        // Calculando médias bimestrais (cada nota já é bimestral, mas vamos agrupar em pares para mostrar)
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[2 * i] + notas[2 * i + 1]) / 2;
        }
        
        // Calculando médias semestrais (2 semestres, cada semestre tem 4 notas)
        double[] mediasSemestrais = new double[2];
        for (int i = 0; i < 2; i++) {
            double somaSemestre = 0;
            for (int j = 0; j < 4; j++) {
                somaSemestre += notas[i * 4 + j];
            }
            mediasSemestrais[i] = somaSemestre / 4;
        }
        
        // Calculando a média final (média das 8 notas)
        double somaTotal = 0;
        for (double nota : notas) {
            somaTotal += nota;
        }
        double mediaFinal = somaTotal / 8;
        
        // Exibindo os resultados
        System.out.println("\n=== RESULTADOS ===");
        
        for (int i = 0; i < mediasBimestrais.length; i++) {
            System.out.printf("Média do %dº bimestre: %.2f\n", i + 1, mediasBimestrais[i]);
        }
        
        for (int i = 0; i < mediasSemestrais.length; i++) {
            System.out.printf("Média do %dº semestre: %.2f\n", i + 1, mediasSemestrais[i]);
        }
        
        System.out.printf("Média final do ano: %.2f\n", mediaFinal);
        
        scanner.close();
    }
}
