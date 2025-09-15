import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Quantas pessoas serão digitadas?: ");
        int npessoas = sc.nextInt();

        String[] nomes = new String[npessoas];
        int[] idades = new int[npessoas];
        Double[] alturas = new Double[npessoas];

        for (int i = 0; i < npessoas; i++) {
            System.out.println("Dados da " + (i+1) + "pessoa:" );
            System.out.println("\n Nome da Pessoa:");
            nomes[i] = sc.next();
            System.out.println("Idade da Pessoa:");
            idades[i] = sc.nextInt();
            System.out.println("Altura da Pessoa:");
            alturas[i] = sc.nextDouble();
        }
        Double soma = 0.0;
        for (int i = 0; i < npessoas; i++) {
            soma += alturas[i];
        }
        Double media = soma / npessoas;

        System.out.println();
        System.out.printf("Media: %.2f\n", media);

        int cont = 0;
        for (int i = 0; i < npessoas; i++) {
            if (idades[i] < 16) {
                cont = cont +1;
            }
        }
        Double percentage = 100.0 * cont / npessoas;

        System.out.printf("Percentage: %.1f\n", percentage);

        for (int i = 0; i < npessoas; i++) {
            if (idades[i] < 16) {
                System.out.println(nomes[i]);
            }
        }

        sc.close();
    }
}
