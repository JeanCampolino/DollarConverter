import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    // Função para converter reais em dólares
    public static double converterParaDolar(double valorEmReais, double taxaDeCambio) {
        return valorEmReais / taxaDeCambio;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o valor em reais (R$): ");
        double valorEmReais = sc.nextDouble();

        System.out.print("Digite a taxa de câmbio (quantos reais valem 1 dólar): ");
        double taxaDeCambio = sc.nextDouble();

        // Chama a função
        double valorEmDolares = converterParaDolar(valorEmReais, taxaDeCambio);

        // Formata o resultado
        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(Locale.US);
        String valorFormatado = formatoMoeda.format(valorEmDolares);

        // Saída
        System.out.println("Com a taxa atual, o valor em dólares é: " + valorFormatado);

        sc.close();
    }
}
